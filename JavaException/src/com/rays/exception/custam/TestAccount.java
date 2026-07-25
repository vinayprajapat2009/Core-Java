package com.rays.exception.custam;

public class TestAccount {
	public static void main(String[] args) {
		
		Account a = new Account();
		
		a.setBalnace(1000);
		System.out.println("current balance: " + a.getBalace() );
		 
		a.withdraw(1000);
	}

}
