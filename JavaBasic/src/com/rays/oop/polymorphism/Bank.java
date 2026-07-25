package com.rays.oop.polymorphism;

public class Bank {
	
	public String getName() {
		return "RBIBank";
	}

	public double interestRate() {
		return 11.0;
	}

	public static Bank getBank(int Bank) {
	   return new Bank();	
	}

}
