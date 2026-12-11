package com.First;

public class CurrentAccount extends BankAccount {
	private static final double overdraft=5000;

	public CurrentAccount(String accountNumber, double balance) {
		super(accountNumber, balance);
		// TODO Auto-generated constructor stub
	}

	@Override
	public void withdraw(double amount) {
		// TODO Auto-generated method stub
		if (amount<=0) {
			throw new IllegalArgumentException("Amount must be more than zero");
		}
		if(amount> getBalance()+ overdraft) {
			double deficit=amount-(getBalance()+overdraft);
			throw new InsufficientBalanceException("OD limit is 5000 only",deficit);
		}
		setBalance(getBalance()-amount);
		System.out.println("Withdrawal successful :"+ amount);
	}
}




