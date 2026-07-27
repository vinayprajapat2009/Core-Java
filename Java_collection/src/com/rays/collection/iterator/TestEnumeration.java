package com.rays.collection.iterator;

import java.util.Enumeration;
import java.util.Vector;

public class TestEnumeration {
	public static void main(String[] args) {
		
		Vector v = new Vector();
		
		
		v.add("mango");
		v.add("apple");
		v.add("banana");
		v.add("orange");
		v.add("chiku");
		v.add("watemalon");
		
		System.out.println("v: " + v);
		System.out.println("---------");
		
		Enumeration	e = v.elements();
		 
		v.add("mango");//No excaption here ----> fail safe
		
		
		while(e.hasMoreElements()) {
		Object o = e.nextElement();
		System.out.println(o);
		}
		
		System.out.println("---------");
		
		System.out.println("v: " + v);
		
		
		
	}

}
