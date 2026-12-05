package com.First;

public class FullTimeEmployee extends Employe{
	private double monthlySalary;
	private double bonus;
	
	public FullTimeEmployee(String name,int id, double monthlySalary, double bonus) {
		super(name,id);
		this.monthlySalary=monthlySalary;
		this.bonus=bonus;
	}

	@Override
	public double calculateSalary() {
		
		return monthlySalary+bonus ;
	}
	

}
