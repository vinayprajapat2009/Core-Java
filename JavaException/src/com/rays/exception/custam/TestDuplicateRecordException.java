package com.rays.exception.custam;

public class TestDuplicateRecordException extends RuntimeException{
	
	public TestDuplicateRecordException() {
		super ("Record not found");
	}

}
