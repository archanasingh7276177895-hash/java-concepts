package com.First;

public abstract class BankAccount {
	private String accountNumber;
	private double balance;
	public BankAccount(String accountNumber,double balance) {
		this.accountNumber=accountNumber;
		this.balance=balance;
		
	}
	public double getBalance() {
		return balance;
	}
	protected void setBalance(double balance) {
		this.balance = balance;
	}
	public void deposit(double amount) {
		if(amount<=0) {
			throw new IllegalArgumentException("Add amount more than zero");
		}
			balance+=amount;
			System.out.println("Deposited"+amount);
	}
	public abstract void withdraw(double amount);

}
