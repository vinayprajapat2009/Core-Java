package com.rays.exception.custam;

public class LoginExcaption extends RuntimeException {

	public LoginExcaption() {
		super("user not found");
	}

}
