package com.First;

public class SmartBankingSystem {
	public static void main(String[] args) {
		BankAccount[] accounts= {
				new SavingsAccount("sav101",2500),
				new CurrentAccount("curr101",10000)
		};
		double[] withdrawls= {2000,5000};
		for (BankAccount account :accounts) {
			System.out.println("Openeing balance :"+ account.getBalance());
			for(double amount :withdrawls) {
				System.out.println("Withdraw money "+ amount);
				try { 
					account.withdraw(amount);
					System.out.println("Balance"+account.getBalance());
				}catch(InsufficientBalanceException e) {
					System.out.println("Transaction failed");
					System.out.println("Reason"+ e.getMessage());
					//System.out.println("Current balance "+e.getBalance());
				}catch(IllegalArgumentException e) {
					System.out.println("Invalid txn"+e.getMessage());
				}
			}
		}
		
	}

}
