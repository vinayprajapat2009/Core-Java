package com.rays.encapsulation;

public class TestAccount {
	public static void main(String[] args) {
		
		Account a1 = new Account();
		
		a1.setnumber("8567738977797");
		a1.settype("current");
		a1.setbalance(1000);
		
		System.out.println("number: " + a1.getnumber());
		System.out.println("type: " + a1.gettype());
		System.out.println("balance: " + a1.getbalance());
	    a1.deposit(500.00);
		a1.withdrawal(200.00);
		a1.withdrawal(100.00);
		
		
		
	}

}
