package com.First;

public class Dianosaur extends Snake{
	public void noOfLegs() {
		System.out.println("Dianosaur has 2 legs..");
	}

	@Override
	public void eat() {
		System.out.println("Dianosaur eats plants..");
	}

	@Override
	public void movement() {
		System.out.println("Dianosaur walks");
	}	

}
