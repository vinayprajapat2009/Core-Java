package com.rays.map;

import java.util.HashMap;
import java.util.Map;

public class TestHashTable {
	public static void main(String[] args) {
		
		Map m = new HashMap();
		
		m.put("one", 1);
		m.put("two", 2);
		m.put("three", 3);
		m.put("fore", 4);
		m.put("five", 5);
		
		System.out.println(m);
		System.out.println(m.get("two"));
		System.out.println("six key " + m.containsKey("six"));
		System.out.println("five key: " + m.containsKey("five"));
		System.out.println("value six: " + m.containsValue(6));
		System.out.println("value five: " + m.containsValue(5));
		System.out.println("----------");
		System.out.println(m.keySet());
		System.out.println(m.values());
		System.out.println(m.entrySet());
		System.out.println("------------");
		System.out.println(m.remove("five"));
		System.out.println(m);
		m.clear();
		System.out.println(m);
	}

}
