
# 🍃 Spring Boot & Microservices – Learning Materials & Documentation

A structured collection of Spring Framework, Spring Boot, Spring Data JPA,
REST API and Microservices notes, practical implementations, assignments
and interview preparation materials.

![Java](https://img.shields.io/badge/Java-21-orange)
![Spring](https://img.shields.io/badge/Spring-Framework-green)
![Spring Boot](https://img.shields.io/badge/Spring-Boot-brightgreen)
![Architecture](https://img.shields.io/badge/Architecture-Microservices-blue)

---

## 📑 Quick Navigation

- [Spring Framework Fundamentals](#-module-1-spring-framework-fundamentals)
- [Spring JDBC](#-module-2-spring-jdbc)
- [Spring Boot Fundamentals](#-module-3-spring-boot-fundamentals)
- [Spring Data JPA](#-module-4-spring-data-jpa)
- [JPA Relationships & Transactions](#-module-5-jpa-relationships--transactions)
- [Spring Web MVC](#-module-6-spring-web-mvc)
- [REST API Development](#-module-7-rest-api-development)
- [JUnit Testing](#-module-8-junit-testing)
- [Spring AOP](#-module-9-Spring-AOP)
- [Compulsory Revision Topics](#-compulsory-revision-topics)
- [Practical Projects](#-practical-projects)
- [Assignments](#-assignments)
- [Interview Preparation](#-interview-preparation)

---

## 📘 Module 1: Spring Framework Fundamentals

| S.No | Topic | Study Material |
| :---: | :--- | :--- |
| 01 | Core Java vs Advanced Java vs Frameworks | [PDF Notes](springcourse_material/1_core_vs_adv_vs_java_frmwrks.pdf) |
| 02 | Layered Architecture | [PDF Notes](springcourse_material/2_Layered_Architecture_Part_2.pdf) |
| 03 | Spring Framework Introduction & Architecture | [PDF Notes](springcourse_material/3_Spring_Framework__Introduction_&_Architecture.pdf) |
| 04 | Spring Core Introduction | [PDF Notes](springcourse_material/4_Spring_Core__Notes.pdf) |

### Interview Preparation

[Spring Framework Interview Questions & Answers](springcourse_material/part1_spring_interview_Q%26Ans.pdf)

---

## 📘 Module 2: Spring JDBC

| S.No | Topic | Study Material |
| :---: | :--- | :--- |
| 05 | Spring JDBC – CRUD Operations | [PDF Notes](springcourse_material/5_Spring_JDBC__Complete_Notes_with_CRUD_Operations.pdf) |
| 06 | Spring JDBC – HikariCP & DataSource | [PDF Notes](springcourse_material/6_springjdbc.pdf) |
| 07 | @Primary and @Qualifier | [PDF Notes](springcourse_material/7_primary%26Qualifier_spring.pdf) |
| 08 | Bean Lifecycle & Configuration | [PDF Notes](springcourse_material/8_BeanLifecycle_%40Bean%40ConfProps.pdf) |
| 09 | Bean Lifecycle Alternatives | [PDF Notes](springcourse_material/9_lifecycle_alternatives.pdf) |

### Interview Preparation

[Spring JDBC Interview Questions & Answers](springcourse_material/spring_jdbc_Q%26A.pdf)

---

## 📘 Module 3: Spring Boot Fundamentals

| S.No | Topic | Study Material |
| :---: | :--- | :--- |
| 10 | Packaging Spring Boot Application as JAR | [PDF Notes](springcourse_material/10_package_spboot_prj_jar.pdf) |
| 11 | Spring Boot Application Runners | [PDF Notes](springcourse_material/11_SpringBootAppRunners.pdf) |
| 12 | Spring MVC – Introduction & Working Flow | [PDF Notes](springcourse_material/12_Spring_MVC_FLOW_Notes.pdf) |
| 13 | Environment Variables & .env Configuration | [PDF Notes](springcourse_material/13_SpBoot_Environment_Variables.pdf) |

### Important Concepts

- Spring Boot Application Packaging
- Executable JAR Files
- ApplicationRunner and CommandLineRunner
- Externalized Configuration
- Environment Variables
- Application Startup Flow

---

## 📘 Module 4: Spring Data JPA

| Date | Topics Covered | Study Material |
| :--- | :--- | :--- |
| 20 Nov 2026 | JDBC to Spring Data JPA – Evolution | [PDF Notes](springcourse_material/14_JDBC_to_DataJPA_Notes.pdf) |
| 21 Nov 2026 | Introduction to Spring Data JPA | [PDF Notes](springcourse_material/15_Spring_Data_JPA_Notes.pdf) |
| 21 Nov 2026 | JPA Annotations, Entity Mapping & ID Generators | [PDF Notes](springcourse_material/16_DataJPA_Mapping_Generators_Part1.pdf) |
| 25 Nov 2026 | Spring Data JPA – Query Operations | [PDF Notes](springcourse_material/17_DataJPA_Query_Operations.pdf) |
| 25 Nov 2026 | JPQL vs Native SQL | [Comparison Notes](springcourse_material/JPQL_and_Native_SQL_difference.pdf) |
| 27 Nov 2026 | Pagination & Sorting | [PDF Notes](springcourse_material/18_DataJPA_Pagination_and_Sorting.pdf) |

### Pagination & Sorting – Practical Demonstration

[Download Product Catalogue HTML Demo](springcourse_material/product-catalogue.html)

> [!NOTE]
> Download the HTML file and open it in a browser to execute
> the Pagination & Sorting demonstration.
> GitHub does not directly execute HTML files from the repository file view.

### Interview Preparation

[Spring Data JPA Interview Questions & Answers](springcourse_material/Spring_Data_JPA_Interview_Questions.pdf)

---

## 📘 Module 5: JPA Relationships & Transactions

| Date | Day | Topics Covered | Resources |
| :--- | :--- | :--- | :--- |
| 30 Nov 2026 | Monday | One-to-One & One-to-Many Relationships | [PDF Notes](springcourse_material/19_JPA_1to1_1toMany_notes.pdf) |
| 04 Dec 2026 | Friday | Many-to-Many Relationships Notes| [PDF Notes](springcourse_material/JPA_ManyToMany_Relationshipe_notes.pdf) |
| 02 Dec 2026 | Wednesday | One-to-Many Relationship – Implementation | [Project Code](orm_relationship_projects) |
| 03 Dec 2026 | Thursday | One-to-Many – Cart, CartItem & Product | [Project Code](orm_relationship_projects/3_cart_products_one2many) |
| 04 Dec 2026 | Friday | Many-to-Many – User & Role | [Project Code](orm_relationship_projects/4_user_role_spboot) |
| 05 Dec 2026 | Saturday | Lazy Loading, @Transactional & JPQL | [Project Code](orm_relationship_projects/5_cart_item_one2many) |

### Additional Study Material

| Topic | Resources |
| :--- | :--- |
| Open Session in View (OSIV), Lazy Loading & Fetch Join | [PDF Notes](springcourse_material/20_OSIV_Lazy_Loading_and_Fetch_Join.pdf) |
| JPQL – JOIN vs JOIN FETCH | [Comparison Notes](springcourse_material/21_JPQL_JOIN_vs_JOIN_FETCH.pdf) |

### Important Concepts

- Entity Relationships
- One-to-One
- One-to-Many
- Many-to-One
- Many-to-Many
- Cascading
- Orphan Removal
- Persistence Context
- Lazy and Eager Loading
- Transaction Management
- N+1 Query Problem
- JPQL Fetch Joins

---

## 📘 Module 6: Spring Web MVC

| Date | Day | Topics Covered | Resources |
| :--- | :--- | :--- | :--- |
| 07 Dec 2026 | Monday | Spring MVC Architecture | [PDF Notes](springcourse_material/22_Spring_Web_MVC_Notes.pdf) |
| 07 Dec 2026 | Monday | Spring Boot MVC – User Management | [Project Code](7_user-mvc-spboot) |
| 08 Dec 2026 | Tuesday | Spring MVC – User CRUD Implementation | [Step-by-Step Notes](springcourse_material/23_Spring_MVC_User_CRUD_Notes.pdf) |
| 08 Dec 2026 | Tuesday | User & Address MVC Assignment | [Assignment PDF](springcourse_material/User_Address_MVC_Assignment.pdf) |
| 10 Dec 2026 | Thursday | Application YAML Configuration | [Updated Project Code](7_user-mvc-spboot) |
| 11 Dec 2026 | Friday | Spring MVC Internal Architecture | [PDF Notes](springcourse_material/24_Spring_MVC_Internal_Architecture.pdf) |

### Important Concepts

- Model-View-Controller Architecture
- DispatcherServlet
- HandlerMapping
- HandlerAdapter
- ViewResolver
- ModelAndView
- @ModelAttribute
- Form Data Binding
- Thymeleaf
- CRUD Operations
- application.properties and application.yml

---

## 📘 Module 7: REST API Development

| Date | Day | Topics Covered | Resources |
| :--- | :--- | :--- | :--- |
| 11 Dec 2026 | Friday | REST API Introduction | [PDF Notes](springcourse_material/25_REST_API_Introduction_Notes.pdf) |
| 11 Dec 2026 | Friday | HTTP Headers & ResponseEntity | [PDF Notes](springcourse_material/27_HTTP_Headers_and_ResponseEntity.pdf) |
| 14 Dec 2026 | Monday | Custom Exceptions & Global Exception Handling | [PDF Notes](springcourse_material/28_Custom_Exceptions_and_Global_Exception_Handler.pdf) |
| 15 Dec 2026 | Tuesday | DTO, Bean Validation & MapStruct | [PDF Notes](springcourse_material/29_Spboot_DTO_Validation_and_MapStruct_Notes.pdf) |
| 16 Dec 2026 | Wednesday | Swagger & OpenAPI Documentation | [PDF Notes](springcourse_material/Emp_Swagger_and_OpenAPI_Notes.pdf) |
| 17 Dec 2026 | Thursday | REST API Versioning | [PDF Notes](springcourse_material/30_Emp_REST_API_DTO_MapStruct_and_Versioning_Notes.pdf) |

### REST API – Practical Implementations

| Topic | Source Code |
| :--- | :--- |
| Swagger & OpenAPI Configuration | [View OpenApiConfig.java](https://github.com/shashank8639/springboot_microservices_projects-material/tree/main/9_product-api/src/main/java/com/example/product_api/config/OpenApiConfig.java) |
| API Versioning | [View ProductVersionView.java](https://github.com/shashank8639/springboot_microservices_projects-material/tree/main/9_product-api/src/main/java/com/example/product_api/service/ProductVersionView.java) |
| Complete Product REST API Project | [View Project](9_product-api) |

---

## 📘 Module 8: JUnit Testing

### JUnit – Tests Implemented with a Simple Java Class

| Date | Day | Topics Covered | Resources |
| :--- | :--- | :--- | :--- |
| 23 Dec 2026 | Wednesday | Introduction to Unit Testing & JUnit Noes | [Junit Notes](springcourse_material/JUnit_Jupiter_Unit_Testing_Notes.pdf) |
| 23 Dec 2026 | Wednesday | Introduction to Unit Testing & JUnit | [Project Code](10_java_unit_test/) |
| 24 Dec 2026 | Thursday | Unit Testing & Mockito | [Project Code](https://github.com/shashank8639/springboot_microservices_projects-material/tree/main/10_java_unit_test/src/com/mockito/demo) |
| 25 Dec 2026 | Friday | WebAPITesting with Unit Testing & Mockito | [Project Code](https://github.com/shashank8639/springboot_microservices_projects-material/tree/main/4_emp_datajpa_spboot/src/test/java/com/data/jpa) |
| 25 Dec 2026 | Friday | MockMVC JUnit Mockito Notes | [Junit Notes](springcourse_material/Spring_Boot_Testing_Day_3.pdf) |

### Concepts Covered

- Introduction to Unit Testing
- Need for Unit Testing
- JUnit Framework
- Writing Test Cases for Simple Java Classes
- Expected Result vs Actual Result
- JUnit Annotations
- Assertion Methods
- Testing Exceptions

### JUnit Annotations & Assertion Methods

| Annotation / Method | Purpose |
| :--- | :--- |
| `@Test` | Identifies a test method |
| `@BeforeEach` | Executes before every test |
| `@AfterEach` | Executes after every test |
| `@BeforeAll` | Executes once before all tests |
| `@AfterAll` | Executes once after all tests |
| `@Disabled` | Temporarily disables a test |
| `assertEquals()` | Compares expected and actual values |
| `assertTrue()` | Verifies a true condition |
| `assertFalse()` | Verifies a false condition |
| `assertNotNull()` | Verifies that an object is not null |
| `assertThrows()` | Verifies an expected exception |

### Practical Implementation

[JUnit Tests Implemented with a Simple Java Class](10_java_unit_test/)

> [!NOTE]
> JUnit is initially implemented using a simple Core Java project
> to understand unit testing independently of Spring Boot.

---

## 📘 Module 9: Spring AOP

| Date | Day | Topics Covered | Notes | Source Code |
| :--- | :--- | :--- | :--- | :--- |
| 29 Dec 2026 | Tuesday | Introduction to Logging (Slf4j) and AOP | [Logging & AOP notes](springcourse_material/Spring_AOP_and_Logging_Notes.pdf) | [Project Code](https://github.com/shashank8639/springboot_microservices_projects-material/tree/main/11_spring-aop-bank/src/main/java/com/example/aopbank/aspect) |
| 30 Dec 2026 | Wednesday | AOP Throwing Returning Pointcut| [Logging & AOP notes](springcourse_material/Spring_AOP_Pointcut_AfterReturning_AfterThrowing.pdf) | [Project Code](https://github.com/shashank8639/springboot_microservices_projects-material/tree/main/11_spring-aop-bank/src/main/java/com/example/aopbank/aspect/LogAspect2.java) |
| 01 Jan 2027 | Friday | AOP Proxy vs CGLIB & Transactional | [ AOP notes](springcourse_material/Spring_AOP_Proxies_Self_Invocation_and_Transaction_Rollback.pdf) | [Project Code](https://github.com/shashank8639/springboot_microservices_projects-material/tree/main/11_spring-aop-bank/src/main/java/com/example/aopbank/aspect) |
| 02 Jan 2027 | Saturday | Actuator Monitoring Performance and Find Issues | [ Actuator notes](springcourse_material/Spring_Boot_Actuator_Production_Troubleshooting_Notes.pdf) | [Project Code](https://github.com/shashank8639/springboot_microservices_projects-material/tree/main/11_spring-aop-bank/src/main/java/com/example/aopbank/controller) |
---

### Important Concepts

- REST Architecture
- HTTP Request and Response
- HTTP Methods
- HTTP Status Codes
- HTTP Headers
- ResponseEntity
- Custom Exceptions
- @RestControllerAdvice
- @ExceptionHandler
- Data Transfer Objects (DTO)
- Bean Validation
- MapStruct
- Swagger and OpenAPI
- API Versioning

---

## 📌 Compulsory Revision Topics

> [!IMPORTANT]
> The following topics are essential for understanding Spring Data JPA
> behaviour, transaction management and database query optimization.
> Revise these concepts before attending technical interviews.

| S.No | Topic | Study Material |
| :---: | :--- | :--- |
| 01 | JPQL vs Native SQL | [Read Notes](springcourse_material/JPQL_and_Native_SQL_difference.pdf) |
| 02 | Open Session in View (OSIV) | [Read Notes](springcourse_material/20_OSIV_Lazy_Loading_and_Fetch_Join.pdf) |
| 03 | Persistence Context & Lazy Loading | [Read Notes](springcourse_material/20_OSIV_Lazy_Loading_and_Fetch_Join.pdf) |
| 04 | N+1 Query Problem & Fetch Joins | [Read Notes](springcourse_material/20_OSIV_Lazy_Loading_and_Fetch_Join.pdf) |
| 05 | JOIN vs JOIN FETCH | [Read Notes](springcourse_material/21_JPQL_JOIN_vs_JOIN_FETCH.pdf) |
| 06 | JPA Relationships & Transactions | [Read Notes](springcourse_material/Spring_Boot_Interview_Part_2_Associations_and_Transactions.pdf) |

---

## 🚀 Practical Projects

### Project 01 – ORM Relationship Implementations

A collection of Spring Boot applications demonstrating entity
relationships using Spring Data JPA and Hibernate.

| Project | Concepts Applied | Source Code |
| :--- | :--- | :--- |
| ORM Relationships | Entity Associations | [View Projects](orm_relationship_projects) |
| Cart, CartItem & Product | One-to-Many Relationship | [View Project](orm_relationship_projects/3_cart_products_one2many) |
| User & Role | Many-to-Many Relationship | [View Project](orm_relationship_projects/4_user_role_spboot) |
| Cart & CartItem | Lazy Loading, Transactions & JPQL | [View Project](orm_relationship_projects/5_cart_item_one2many) |

---

### Project 02 – User Management System (Spring MVC)

**Class Date:** 07 December 2026

**Concepts Applied:**

- Spring Web MVC
- Thymeleaf
- Layered Architecture
- Spring Data JPA
- Form Data Binding
- CRUD Operations
- YAML Configuration

| Resource | Link |
| :--- | :--- |
| Complete Project | [View Source Code](7_user-mvc-spboot) |
| MVC Architecture | [PDF Notes](springcourse_material/22_Spring_Web_MVC_Notes.pdf) |
| CRUD Implementation Steps | [PDF Notes](springcourse_material/23_Spring_MVC_User_CRUD_Notes.pdf) |
| Internal Architecture | [PDF Notes](springcourse_material/24_Spring_MVC_Internal_Architecture.pdf) |

---

### Project 03 – Product REST API

**Concepts Applied:**

- RESTful Web Services
- CRUD Operations
- ResponseEntity
- HTTP Status Codes
- Global Exception Handling
- DTO and Bean Validation
- MapStruct
- Swagger & OpenAPI
- API Versioning

| Resource | Link |
| :--- | :--- |
| Complete Project | [View Source Code](9_product-api) |
| REST API Introduction | [PDF Notes](springcourse_material/25_REST_API_Introduction_Notes.pdf) |
| HTTP Headers & ResponseEntity | [PDF Notes](springcourse_material/27_HTTP_Headers_and_ResponseEntity.pdf) |
| Exception Handling | [PDF Notes](springcourse_material/28_Custom_Exceptions_and_Global_Exception_Handler.pdf) |
| DTO, Validation & MapStruct | [PDF Notes](springcourse_material/29_Spboot_DTO_Validation_and_MapStruct_Notes.pdf) |
| OpenAPI Configuration | [View Code](https://github.com/shashank8639/springboot_microservices_projects-material/tree/main/9_product-api/src/main/java/com/example/product_api/config/OpenApiConfig.java) |
| API Versioning Implementation | [View Code](https://github.com/shashank8639/springboot_microservices_projects-material/tree/main/9_product-api/src/main/java/com/example/product_api/service/ProductVersionView.java) |

---

### Project 04 – Employee REST API (Reference Material)

Employee-based examples demonstrating REST API development,
documentation, DTO mapping and versioning.

| Resource | Link |
| :--- | :--- |
| Swagger & OpenAPI Documentation | [PDF Notes](springcourse_material/Emp_Swagger_and_OpenAPI_Notes.pdf) |
| DTO, MapStruct & API Versioning | [PDF Notes](springcourse_material/30_Emp_REST_API_DTO_MapStruct_and_Versioning_Notes.pdf) |

---

### Project 05 – Java Unit Testing with JUnit

**Class Date:** 23 December 2026 – Wednesday

**Technology Stack:** Core Java and JUnit 5.

**Objective:** Understand how individual Java methods can be
tested automatically using JUnit.

| Resource | Link |
| :--- | :--- |
| Complete JUnit Project | [View Source Code](10_java_unit_test/) |

---

## 📝 Assignments

### Assignment 01 – User & Address Management System

**Assigned Date:** 08 December 2026 – Tuesday

**Technology Stack:** Spring Boot, Spring MVC, Spring Data JPA and Thymeleaf.

**Concepts to Apply:**

- Layered Architecture
- Entity Relationships
- One-to-One Mapping
- Spring Data JPA Repository
- Service Layer
- MVC Controller
- Thymeleaf Forms
- CRUD Operations

[Download Assignment – Problem Statement & Requirements](springcourse_material/User_Address_MVC_Assignment.pdf)

---

## 🎯 Interview Preparation

### Topic-wise Interview Questions

| Part | Topic | Study Material |
| :---: | :--- | :--- |
| Part 1 | Spring Framework Fundamentals | [Questions & Answers](springcourse_material/part1_spring_interview_Q%26Ans.pdf) |
| Part 2 | Spring JDBC | [Questions & Answers](springcourse_material/spring_jdbc_Q%26A.pdf) |
| Part 3 | Spring Data JPA | [Questions & Answers](springcourse_material/Spring_Data_JPA_Interview_Questions.pdf) |

### Consolidated Spring Boot Interview Questions

> [!IMPORTANT]
> Complete all three parts of the consolidated interview material.
> Practice the concepts along with their corresponding code examples.

| Part | Topics Covered | Study Material |
| :---: | :--- | :--- |
| Part 1 | Spring Boot Fundamentals & Spring Data JPA | [Download PDF](springcourse_material/Spring_Boot_Interview_Part_1_Fundamentals_and_JPA.pdf) |
| Part 2 | JPA Associations & Transactions | [Download PDF](springcourse_material/Spring_Boot_Interview_Part_2_Associations_and_Transactions.pdf) |
| Part 3 | Spring MVC & REST API | [Download PDF](springcourse_material/Spring_Boot_Interview_Part_3_MVC_and_REST_API.pdf) |

---

## 📊 Course Progress

| Module | Topics | Status |
| :---: | :--- | :--- |
| 01 | Spring Framework Fundamentals | Completed |
| 02 | Spring JDBC | Completed |
| 03 | Spring Boot Fundamentals | Completed |
| 04 | Spring Data JPA | Completed |
| 05 | JPA Relationships & Transactions | Completed |
| 06 | Spring Web MVC | Completed |
| 07 | REST API Development | Completed |
| 08 | JUnit Testing | Completed |
| 09 | Spring Boot Testing & Mockito | Completed |
| 10 | Microservices Architecture | Upcoming |
---

## 📂 Course Resources

| Resource | Description |
| :--- | :--- |
| [Spring Course Material](springcourse_material/) | Complete PDF notes and interview materials |
| [ORM Relationship Projects](orm_relationship_projects/) | JPA and Hibernate practical implementations |
| [Spring MVC Project](7_user-mvc-spboot/) | User Management System |
| [REST API Project](9_product-api/) | Product REST API implementation |
| [Complete GitHub Repository](https://github.com/shashank8639/springboot_microservices_projects-material) | All course materials and projects |
| [Java Unit Testing Project](10_java_unit_test/) | JUnit annotations, assertions and test cases |

---

**Last Updated:** 23 December 2026

*Understand the architecture. Implement the concepts. Build enterprise applications.*

