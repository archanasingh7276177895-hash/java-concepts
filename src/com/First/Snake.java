package com.First;

public class Snake extends Animal { // cat is child class and animal is parent class
	
	public void movement() {
		System.out.println("Snake crawls...");
	}

	@Override
	public void eat() {
		System.out.println("Snake eats ....");
	}

}
