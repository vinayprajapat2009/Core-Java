package com.rays.collection;

public class Student {
	
	private String name;
	private int rollNo;
	private String subject;
	
	public Student(String name, int RollNo, String subject) {
		this.name = name;
		this.rollNo = RollNo;
		this.subject = subject;
		
	 
	}
	@Override
	public String toString() {
	      return "name: " + name + ", rollNo: " + rollNo + ",subject: " + subject;
	}
	
		
	}


