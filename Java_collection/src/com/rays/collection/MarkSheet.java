package com.rays.collection;

public class MarkSheet {
	
	private String name;
	private int rollNo;
	private int marks;
	private String subject;

     
	public MarkSheet(String name, int rollNo, int marks, String subject) {
		this.name = name;
		this.rollNo = rollNo;
		this.marks = marks;
		this.subject = subject;
		
	}
	 @Override
	public String toString() {
	   return "name: " + name + ",rollNo: " + rollNo + ",marks: " + marks + ",subject: " + subject; 
	 }
}