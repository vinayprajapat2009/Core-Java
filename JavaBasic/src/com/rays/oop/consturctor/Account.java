package com.rays.oop.consturctor;

public class Account {
	
	private String number;
	private String accounType;
	private double balance;
	
	public Account() {
		System.out.println("This is default constructor");
	}
	
	public Account(String number, String accountType, double balance) {
		this.number = number;
		this.accounType = accountType;
		this.balance = balance;	
	}

	public String getNumber() {
		return number;
	}
	public String getAccounType() {
		return accounType;
	}
	

	public double getBalance() {
		return balance;
	}	
	}
	


