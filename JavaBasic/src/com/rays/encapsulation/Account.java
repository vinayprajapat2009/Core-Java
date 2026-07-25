package com.rays.encapsulation;

public class Account {

	private String number;
	private String type;
	private double balance;

	public String getnumber() {
		return this.number;
	}

	public void setnumber(String number) {
		this.number = number;
	}

	public String gettype() {
		return this.type;
	}

	public void settype(String type) {
		this.type = type;
	}

	public double getbalance() {
		return this.balance;
	}

	public void setbalance(double balance) {
		this.balance = balance;
	}

	public void deposit(double amt) {
		balance = balance + amt;
		System.out.println("total balance after deposit: " + balance);
	}

	public void withdrawal(double amt) {
		if (amt > balance) {
			System.err.println("insufficent fund transfer");
		} else {
			balance = balance - amt;
			System.out.println("total balance after withdrawal: " + balance);

		}

	}
}
