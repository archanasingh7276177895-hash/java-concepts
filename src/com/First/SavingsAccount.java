package com.First;

public class SavingsAccount extends BankAccount{
	private static final double Mini_bln=1000;
	public SavingsAccount(String accountNumber, double balance) {
		super(accountNumber, balance);
		// TODO Auto-generated constructor stub
	}
	@Override
	public void withdraw(double amount) {
		// TODO Auto-generated method stub
		if(amount<=0) {
			throw new IllegalArgumentException("Add amount more than zero");
		}
		if (getBalance()-amount<Mini_bln) {
			double deficit=Mini_bln-(getBalance()-amount);
			
		throw new InsufficientBalanceException("Minimum balance is 1000",deficit);
		
	}
	setBalance(getBalance()-amount);
	System.out.println("Withdrawal successful" + amount);
	
	
	} 
}
