# Spring AOP — Bank Transfer Application

A classroom project for learning why Spring AOP exists, how all five advice types
work, and how Spring's proxy-based transaction management relates to AOP.

**Stack:** Java 21, Spring Boot 3.5.8, Maven, Spring Web, Spring AOP, JdbcClient,
H2, Bean Validation and JUnit. No Lombok, MySQL, Docker or external credentials
are needed. This is a local teaching application, not banking software.

## 1. Start the application

In Eclipse / STS: File → Import → Maven → Existing Maven Projects. Select the
folder containing pom.xml, then run AopBankApplication.java as a Spring Boot App.

Or in a terminal (Java 21 and Maven installed):

```bash
mvn clean test
mvn spring-boot:run
```

Open http://localhost:8080/api/accounts or import
`Spring_AOP_Bank.postman_collection.json` into Postman.

The database runs in memory and resets whenever the application restarts.
The seed accounts are Ramesh (ID 1, 10000.00) and Suresh (ID 2, 5000.00).
Restart before repeating the exact balance examples.

## 2. Architecture and files

```text
Controller → Spring AOP proxy → BankService → AccountRepository → H2
                   |
                   +-- BankingAspect (logging and timing)
                   +-- Transaction interceptor (@Transactional)

src/main/java/com/example/aopbank/
  AopBankApplication.java
  aspect/BankingAspect.java          All five advice types and shared pointcut
  baseline/PlainBankService.java    Duplicated manual logging before AOP
  controller/BankController.java    Account and transfer endpoints
  controller/DemoController.java    Before/after comparison and proxy tests
  service/BankService.java          Clean business logic; transactional transfer
  service/ProxyDemoService.java     External call vs. self-invocation
  repository/AccountRepository.java SQL and row mapping using JdbcClient
  model/Account.java
  dto/TransferRequest.java
  dto/TransferReceipt.java
  exception/                        Custom exceptions and REST error responses
src/main/resources/
  application.yml                   Local H2 and logging settings
  schema.sql, data.sql               Creates and seeds the account table
src/test/java/
  .../BankApplicationTest.java      Integration tests
```

## 3. Classroom demonstration: 75 minutes

| Time | Topic | What to show |
|---|---|---|
| 0–10 min | Why AOP? | Compare PlainBankService with BankService. Run the manual baseline endpoints. |
| 10–20 min | AOP terminology | Identify aspect, advice, join point and pointcut in BankingAspect. |
| 20–30 min | Setup and expression | Explain starter-aop, @Aspect, @Component and @Pointcut. Show shared expression. |
| 30–40 min | @Before and @After | Run GET balance and GET missing account. Both enter and finish. |
| 40–50 min | @AfterReturning and @AfterThrowing | Compare successful balance retrieval with an insufficient-balance transfer. |
| 50–65 min | @Around | Debug into proceed(), measure time, explain finally and rethrowing. |
| 65–70 min | Proxy and @Transactional | Show proxy details, external/self invocation and forced rollback. |
| 70–75 min | Interview questions | Discuss which advice to choose and what self-invocation means. |

## 4. Step-by-step practical (use Postman or bank.http)

### Step A — Show the problem: no AOP

GET /api/demo/without-aop/accounts/1
GET /api/demo/without-aop/accounts/1/balance

Open PlainBankService.java. Both methods include nearly identical try/catch/finally
logging and timing. Only the database/business operation differs.

Expected console pattern:
```text
[MANUAL] checkBalance started
[MANUAL] checkBalance succeeded
[MANUAL] checkBalance finished in … ms
```

### Step B — Show the solution: apply AOP

GET /api/accounts/1
GET /api/accounts/1/balance

Open BankService.java. The checkBalance method is now just:

```java
public BigDecimal checkBalance(long id) {
    return repository.findById(id).balance();
}
```

Expected body: 10000.00 (fresh database). No call to the aspect exists in the
business method, but all the matching advice executes automatically:

```text
[AROUND START] BankService.checkBalance(..)
[BEFORE] BankService.checkBalance(..)
[AFTER RETURNING] BankService.checkBalance(..) succeeded; result type: BigDecimal
[AFTER] BankService.checkBalance(..) finished (success or failure)
[AROUND END] BankService.checkBalance(..) took ... ms
```

Execution time varies with your machine. Compare endpoint response bodies, not
execution durations. The aim is separation of concerns, not faster SQL.

### Step C — Failure case: @AfterThrowing

GET /api/accounts/999
Expected: HTTP 404 and {"error":"Account not found"}.

```text
[AROUND START] BankService.getAccount(..)
[BEFORE] BankService.getAccount(..)
[AFTER THROWING] BankService.getAccount(..) failed: BankException
[AFTER] BankService.getAccount(..) finished (success or failure)
[AROUND END] BankService.getAccount(..) took ... ms
```

Observe: @AfterReturning is absent. @After still runs. @AfterThrowing logs but
does not handle the exception; the exception propagates to GlobalExceptionHandler
(@RestControllerAdvice), which generates the HTTP response. They solve different
problems. Invalid request bodies can be rejected before the service is invoked,
so a service-level aspect does not see those validation exceptions.

### Step D — Business operation: money transfer (HTTP 200)

POST /api/transfers
Content-Type: application/json

```json
{
  "fromAccountId": 1,
  "toAccountId": 2,
  "amount": 1000.00,
  "simulateFailure": false
}
```

GET /api/accounts now shows Ramesh 9000.00, Suresh 6000.00 (fresh database first).
The service performs both balance changes in one transaction. Observe the
success log and execution time, without any duplicated logging code.

### Step E — Insufficient funds (HTTP 409)

POST /api/transfers with amount 20000.00, simulateFailure false.
There is no debit or credit. The after-throwing advice logs a BankException.

### Step F — Transaction rollback (HTTP 500, intentional lab failure)

POST /api/transfers with amount 1000.00, simulateFailure true.
The service debits the sender and then deliberately throws a RuntimeException
before crediting the receiver. Check GET /api/accounts afterward.

If Step D has already been run once, balances remain 9000.00 and 6000.00.
Otherwise, on a fresh database, they remain 10000.00 and 5000.00.

Explain: @Transactional causes Spring's transaction interceptor to roll back
the debit. BankingAspect only logs and measures the invocation; it is not
responsible for the database rollback. This switch exists solely for teaching.

### Step G — Prove the proxy and self-invocation

GET /api/demo/proxy

Expected: aopProxy=true, classBasedProxy=true, targetClass is BankService;
runtimeClass contains a generated Spring CGLIB class name.

GET /api/demo/transaction/external
Expected: {"transactionActive":true}

GET /api/demo/transaction/self-invocation
Expected: {"transactionActive":false}

The controller calls a Spring-managed proxy. Its external call to the public
@Transactional method activates the transaction. However, callInternally()
uses this.transactionActive() on the target itself, bypassing the transactional
interceptor. This lab begins with no ambient transaction. The outer method can
still be advised; it is its inner self-call that skips advice.

## 5. AOP vocabulary in this code

| Term | Example |
|---|---|
| Cross-cutting concern | Logging or method timing across service methods |
| Aspect | BankingAspect (class grouping advice and pointcuts) |
| Join point | A method execution in Spring AOP, e.g. checkBalance |
| Pointcut | Expression selecting applicable service methods |
| Advice | Code executed before/after/around matched execution |
| Target | Actual BankService instance |
| Proxy | Spring-managed wrapper intercepting calls |
| Weaving | Linking advice to target; Spring AOP uses runtime proxies |

Dependency: spring-boot-starter-aop. With Spring Boot's AOP auto-configuration,
@AspectJ-style aspects are recognized; @EnableAspectJAutoProxy is not necessary
for this project. @Aspect describes the component as an aspect; @Component
registers it as a Spring bean.

### Read the pointcut expression

```java
@Pointcut("execution(public * com.example.aopbank.service..*(..))")
public void serviceMethods() {}
```

- execution: matches method executions.
- public: selects public methods.
- first *: any return type.
- com.example.aopbank.service..: service package and subpackages.
- last *: any method name.
- (..): any number and types of arguments.

The baseline class is in a different package, so it does not match. Neither
controllers nor repositories match. The empty @Pointcut method is just a name
for a reusable expression.

### Advice and execution flow

Normal: Around start → Before → target/transaction → AfterReturning → After →
Around end → return to caller.

Exceptional: Around start → Before → target/transaction throws → AfterThrowing
→ After → Around end → exception propagates to caller.

Here the five advice methods are declared in one aspect; Spring provides
precedence for distinct advice types. @Order(10) puts this aspect outside the
default transaction advisor. Multiple aspects may need explicit ordering.

The two lines inside @Around that matter most:
```java
long start = System.nanoTime();
try {
    return pjp.proceed();
} finally {
    // measure elapsed time
}
```
proceed continues the chain to the target, returning its original result.
If proceed is omitted, the normal downstream execution does not occur.
If the method throws, finally still measures time; the exception propagates.
Do not swallow an exception or accidentally discard the return value.

For classroom clarity, all five advice types log in this project. In a real
system, select only the advice required and avoid noisy duplicated logging.
Do not log passwords, tokens, sensitive arguments, detailed financial data
or raw response bodies. These demonstration logs are not a durable audit trail.

## 6. Debugger experiment

1. Put a breakpoint on measureExecutionTime in BankingAspect.
2. Put breakpoints on before(), afterReturning(), afterThrowing(), after().
3. Put a breakpoint on BankService.checkBalance().
4. Debug the Spring Boot main class. Call GET /api/accounts/1/balance.
5. Step Into pjp.proceed(); observe the invocation chain and the target.
6. Call GET /api/accounts/999 to compare exceptional execution.

## 7. Interview questions

1. Why is AOP useful? Separation of cross-cutting concerns from business logic.
2. Difference between join point and pointcut? A join point is a method
   execution; a pointcut selects which join points should be advised.
3. Difference between @After and @AfterReturning? @After has finally
   semantics; @AfterReturning only runs on normal completion.
4. Does @AfterThrowing handle exceptions? Not automatically; the exception
   still propagates unless another component handles it.
5. Why use ProceedingJoinPoint for @Around? To control whether the remaining
   chain executes and observe its result.
6. Why can @Transactional fail on self-invocation? The inner call misses
   the proxy interception that normally creates the transaction.
7. Does AOP make business code faster? No inherent speedup; it improves
   separation and reuse, and may add interception overhead.

## 8. Practice assignment

- Add a public statement-summary method to BankService and a matching GET
  endpoint. Do not add logging in the new method. Verify that advice runs.
- Change the pointcut to target transfer(..) only, predict console output,
  then restore the service-wide expression.
- Add a separate service for a transactional operation and call it via
  constructor injection; verify that the call now crosses a proxy.

## 9. Scope and reference

This lab is deliberately local (server binds to 127.0.0.1), uses fake accounts,
and lacks authentication, authorization, idempotency, a financial ledger and
production safeguards. Do not use it for real money or deploy as-is.

Official Spring Framework reference:
- https://docs.spring.io/spring-framework/reference/core/aop/introduction-defn.html
- https://docs.spring.io/spring-framework/reference/core/aop/ataspectj/advice.html
- https://docs.spring.io/spring-framework/reference/core/aop/proxying.html
- https://docs.spring.io/spring-framework/reference/data-access/transaction/declarative/annotations.html

## 10. Verification

All seven integration tests passed in the preparation environment using Java 21
and Maven with an alternate Eclipse compiler configuration (the environment had
a Java runtime but no javac). The delivered POM is the normal Maven/JDK build.
The test-only Mockito configuration selects the subclass mock maker; the tests
use real Spring beans and an in-memory database, not Mockito mocks.
