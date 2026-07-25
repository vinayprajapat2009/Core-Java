package com.rays.encapsulation;

import java.text.ParseException;
import java.text.SimpleDateFormat;

public class TestPerson {
	public static void main(String[] args) throws  ParseException {
		
		SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
		
		person p1 = new person();
		
		p1.setname("Ram");
		p1.setaddress("indore");
		p1.setdob(sdf.parse("2009-02-17"));
		 
		System.out.println("name: " + p1.getname());
		System.out.println("address: " + p1.getaddress());
		System.out.println("dob: " + sdf.format(p1.getdob()));
		System.out.println("age: " + p1.getAge(p1.getdob()));
		
		System.out.println("----------");
		
		person p2 = new person(); 
		
		p2.setname("shyam");
		p2.setaddress("dewas");
		p2.setdob(sdf.parse("2008-02-16"));
		
		System.out.println("p2 name: " + p2.getname());
		System.out.println("p2 address: " + p2.getaddress());
		System.out.println("p2 dob: " + sdf.format(p2.getdob()));
		System.out.println("p2 Age: " + p2.getAge(p2.getdob()));
		
		
		 
	}
}


