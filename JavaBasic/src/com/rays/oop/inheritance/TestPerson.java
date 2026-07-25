package com.rays.oop.inheritance;

import java.text.ParseException;
import java.text.SimpleDateFormat;

public class TestPerson {
	public static void main(String[] args) throws ParseException {
		  
		System.out.println("---Businessman---");
		SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
		Businessman b = new Businessman();
		  
		b.setAddress("indore");
		b.setName("vinay");
		b.setIncome(90000.00);
		b.setDob(sdf.parse("2009-02-17"));
		
		 System.out.println("b Address: " + b.getAddress());
		 System.out.println("b name: " + b.getName());
		 System.out.println("b income: " + b.getIncome());
		 System.out.println("b dob: " + sdf.format(b.getDob()));
		   
		 System.out.println("---Doctor---");
		 
		 Doctor d = new Doctor();
		 
		 d.setAddress("ujjain");
		 d.setName("ram");
		 d.setDob(sdf.parse("2008-01-16"));
		 d.setRegisteation("Ri9789621");
		 
		 System.out.println("d Address: " + d.getAddress());
		 System.out.println("d name: " + d.getName());
		 System.out.println("d dob: " + sdf.format(d.getDob()));
		 System.out.println("d Registeation: " + d.getRegisteation());
		 
		 System.out.println("---Student---");
		 
		 Student s = new Student();
		 
		 s.setAddress("dewas");
		 s.setName("shyam");
		 s.setDob(sdf.parse("2007-03-15"));
		 s.setMarks(60);
		 s.setRollNo("453438033");
	     
		 System.out.println("s address: " + s.getAddress());
		 System.out.println("s name: " + s.getName());
		 System.out.println("s dob: " + sdf.format(s.getDob()));
		 System.out.println("s marks: " + s.getMarks());
		  System.out.println("s RollNo: " + s.getRollNo());
		
		}
		
	}


