package com.rays.oop.abstraction;

public class Student extends Person implements Mathematic, Bio{

	@Override
	public void Bio() {
       System.err.println("Bio");		
	}

	@Override
	public void Physics() {
      System.out.println("physics");		
	}

	@Override
	public void physics() {
System.out.println("physics");		
	}

	@Override
	public void Chemistry() {
      System.out.println("Chemistry");
      
	}

	@Override
	public void Mathematic() {
		System.out.println("Mathematic");
	}

	
}
