package com.First;

public interface Authenticate {
	public String password="4568";
	
	static void forgetPassword() {
		System.out.println("Enter new password");
	}

	void login();
}
