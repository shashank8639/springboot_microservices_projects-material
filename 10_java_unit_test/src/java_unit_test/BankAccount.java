package java_unit_test;

public class BankAccount {

	private double balance;
	private String accountHolder;
	public BankAccount(String accountHolder, double balance) {
		super();
		this.balance = balance;
		this.accountHolder = accountHolder;
	}
	public double getBalance() {
		return balance;
	}
	public void setBalance(double balance) {
		this.balance = balance;
	}
	public String getAccountHolder() {
		return accountHolder;
	}
	public void setAccountHolder(String accountHolder) {
		this.accountHolder = accountHolder;
	}
	
	public void deposit(double amount) {

		if(amount <= 0)
			throw new IllegalArgumentException("Invalid Amount");
		
		balance += amount;
	}
	public void withdraw(double amount) {

		if(amount <= 0)
			throw new IllegalArgumentException("Invalid Amount");
		
		//check the funds
		if(!hasSufficientBalance(amount))
			throw new IllegalArgumentException("Insufficient balance");
		
		balance -= amount;
	}
	
	public boolean hasSufficientBalance(double amount) {

		return balance >= amount;
	}
	
	
	
}
