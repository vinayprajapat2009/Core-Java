package com.rays.oop.consturctor;

public class TestAccount {
	public static void main(String[] args) {
		
		Account a1 = new Account("597497218", "saving", 50000.00);
		
		System.out.println(a1.getNumber());
		System.out.println(a1.getAccounType());
		System.out.println(a1.getBalance());
	}

}
