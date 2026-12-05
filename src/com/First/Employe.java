package com.First;

public abstract class Employe {
	// declare variables
	protected String  name;
	protected int id;
	
	//construtor
	public Employe(String name, int id) {
		this.name=name;
		this.id=id;
	}
	//create abstract method
	public abstract double calculateSalary();
	
	//create concrete method
	public void displayDetails() {
		System.out.println("Employee name :" + name);
		System.out.println("Employee id :"+id);
		System.out.println("Employee salary :"+calculateSalary());
	}

}

	

