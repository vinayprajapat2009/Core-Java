package com.rays.collection;

import java.util.ArrayList;
import java.util.Collection;

public class TestCollection {
	public static void main(String[] args) {
		
		Collection c = new ArrayList();
		
		c.add(21);
		c.add("mango");
		c.add(5.4);
		c.add('D');
		c.add(true);
		 
		System.out.println("size of c is: " + c.size());
		System.out.println("----------");
		System.out.println(c);
		System.out.println("mango is available: " + c.contains("mango"));
		System.out.println("Orange is available: " + c.contains("Orange"));
		c.remove("mango");
		System.out.println("-------");
		System.out.println("mango is available: " + c.contains("mango"));
		System.out.println("size of c is: " + c.size());
		c.clear();
		System.out.println("size of c is: " + c.size());
		
	}

}
