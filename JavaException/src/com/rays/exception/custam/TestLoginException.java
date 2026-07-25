package com.rays.exception.custam;

public class TestLoginException {
	public static void main(String[] args) {

		String login = "admin123";

		if (login == "admin") {
			System.out.println("user found");
		} else {
			throw new LoginExcaption();
		}
	}
}
