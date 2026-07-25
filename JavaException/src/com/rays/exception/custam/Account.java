package com.rays.exception.custam;

public class Account {

	private double balance;
	  
	
	public Double getBalace() {
		return balance;
	}
	public void setBalnace(double balance) {
		this.balance = balance;
	}
	
	public void withdraw(double amount) {
		if(amount > this.balance) {
			throw new insufficentFundException();
		}else {
			this.balance = balance - amount;
			System.out.println("new balance: " + this.balance);
		}
	}
}
