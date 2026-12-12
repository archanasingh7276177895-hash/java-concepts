package com.First;

public interface Authentications {
	
	String name = "user";
	String version = "1.0.0.1";
	
	// 1. Abstract method
	void login();

	// 2. Static method
	static void logout() {
		System.out.println("Logout successful.");
	}
}