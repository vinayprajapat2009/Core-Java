package com.rays.oop.abstraction;

public class TestStudent  {
	public static void main(String[] args) {
		
		Mathematic m = new Student();
		 
		m.Chemistry();
		m.physics();
		m.Mathematic();
		
		System.out.println("---------");
		
		Bio b = new Student();
		
	   b.Bio();
		b.Physics();
		b.Chemistry();

	}

}
