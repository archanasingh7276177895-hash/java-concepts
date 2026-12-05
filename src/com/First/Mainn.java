package com.First;

public class Mainn {


	public static void main(String[] arg) {
		Employe emp=new FullTimeEmployee("Archana",101,50000,10000);
		Employe emp2=new ContractEmployee("Om",102,60000,2);
		emp.displayDetails();
		emp2.displayDetails();
		
		
		
	}
}
