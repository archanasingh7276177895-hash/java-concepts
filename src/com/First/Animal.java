package com.First;

public class Animal {
	public String name;
	public String type;
	public String category;
	
	public void eat() {
		System.out.println("Animal is eating...");
	}
	public static void main(String[] args) {
        Snake cobra= new Snake();
        cobra.name ="Cobra";
        cobra.type="Reptile";
        cobra.eat();
        cobra.movement();
        
        Dianosaur dino =new Dianosaur();
        dino.eat();
        dino.noOfLegs();
         
        
        Cow cow=new Cow();
        cow.eat();
		
	}
}
