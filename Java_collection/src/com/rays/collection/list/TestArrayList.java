package com.rays.collection.list;

import java.util.ArrayList;
import java.util.List;

public class TestArrayList {
	public static void main(String[] args) {
		
		List list = new ArrayList();
		
		list.add(0, "Mango");
		list.add(1, "Orange");
		list.add(2, "Banana");
		list.add(3, "Apple");
		list.add("WaterMalon");
		list.add(4, "Chiku");
		list.add("Mango");
		
		System.out.println(list);
		System.out.println(list.get(4));
		System.out.println(list.get(5));
		list.remove(5);
		System.out.println(list.get(5));
		list.set(2, "chiku");
		System.out.println(list.get(2));
		System.out.println(list.indexOf("Mango"));
		System.out.println(list.lastIndexOf("Mango"));
		}

}
