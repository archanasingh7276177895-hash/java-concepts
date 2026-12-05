package com.First;

public class Authorization implements Authenticate,Authenticator{

	@Override
	public void login() {
		System.out.println("Login successful");
		
	}
	public static void main(String[] args) {
		Authorization a =new Authorization();
		a.login();
		Authenticate.forgetPassword();
		Authenticator.logout();
		System.out.println("user id:"+ Authenticator.userId);
		System.out.println("Authenticator password" +Authenticator.password);
		System.out.println("Authenticate password "+ Authenticate.password);
		
	}
}
