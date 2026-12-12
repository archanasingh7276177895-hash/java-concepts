package com.First;

public class Bank implements Authentications {
	public String custName;
	private String accountNo;
	public String IFSC;
	public String type;
	private String balance;

	public Bank() {
		super();
	}

	public Bank(String custName, String accountNo, String IFSC, String type, String balance) {
		super();
		this.custName = custName;
		this.accountNo = accountNo;
		this.IFSC = IFSC;
		this.type = type;
		this.balance = balance;
	}

	public String getAccountNo() {
		return accountNo;
	}

	public void setAccountNo(String accountNo) {
		this.accountNo = accountNo;
	}

	public String getBalance() {
		return balance;
	}

	public void setBalance(String balance) {
		this.balance = balance;
	}

	@Override
	public void login() {
		System.out.println("Bank login verified for customer: " + custName + " (Account: " + accountNo + ")");
	}

	@Override
	public String toString() {
		return "Bank [custName=" + custName + ", accountNo=" + accountNo + ", IFSC=" + IFSC + ", type=" + type
				+ ", balance=" + balance + "]";
	}
}