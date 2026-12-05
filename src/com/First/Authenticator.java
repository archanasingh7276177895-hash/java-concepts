package com.First;

public interface Authenticator{
	public int userId=101;
	public String password="1234";
	void login();
	
	static void logout() {
		System.out.println("User logged out");
	}
	
	
}
