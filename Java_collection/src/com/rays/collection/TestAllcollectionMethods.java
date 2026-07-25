package com.rays.collection;

import java.util.ArrayList;
import java.util.Collection;

public class TestAllcollectionMethods {
	
	public static void main(String[] args) {
		
		Collection c1 = new ArrayList();
		
		c1.add(15);
		c1.add("mango");
		c1.add(5.5);
		c1.add('a');
		c1.add(true);
		
		System.out.println("size of c1 is: " + c1.size());
		System.out.println(c1);
		 
		System.out.println("-----------");
		
		Collection c2 = new ArrayList();
		
		c2.add(20);
		c2.add("Orange");
		c2.add(4.5);
		c2.add('b');
		c2.add(false);
		
		System.out.println("size of c2 is: " + c2.size());
		System.out.println(c2);
		
		
		System.out.println("----------");
		System.out.println(c1.containsAll(c2));
		c1.addAll(c2);
		System.out.println("new size of c1 is: " + c1.size());
		System.out.println(c1);
		c1.removeAll(c2);
		System.out.println("new size of c1 is: " + c1.size());
		System.out.println(c1);
		
	}

}
