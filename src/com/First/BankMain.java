package com.First;

import java.util.Scanner;

public class BankMain {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		// 1. Using Default Constructor + Setters (idfc)
		Bank idfc = new Bank();
		System.out.println("Enter IDFC Bank details:");

		System.out.print("Enter customer name: ");
		idfc.custName = sc.nextLine();

		System.out.print("Enter account type: ");
		idfc.type = sc.next();

		System.out.print("Enter account no: ");
		idfc.setAccountNo(sc.next());

		System.out.print("Enter IFSC: ");
		idfc.IFSC = sc.next();

		System.out.print("Enter balance: ");
		idfc.setBalance(sc.next());

		idfc.login();
		System.out.println(idfc);

		System.out.println("-----------------------------------");

		// 2. Using Parameterized Constructor (slice)
		System.out.println("Enter Slice details (Name AccountNo IFSC Type Balance):");
		Bank slice = new Bank(sc.next(), sc.next(), sc.next(), sc.next(), sc.next());

		System.out.println("App Version: " + Authentications.version);
		System.out.println("Customer Name: " + slice.custName);
		System.out.println("Account Type: " + slice.type);
		System.out.println("Account No: " + slice.getAccountNo());
		System.out.println("Balance: " + slice.getBalance());

		slice.login();
		Authentications.logout();

		sc.close();
	}
}