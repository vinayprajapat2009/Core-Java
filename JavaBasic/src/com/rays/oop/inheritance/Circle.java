package com.rays.oop.inheritance;

public class Circle extends Shape  { 
	  
	private int radius;
	  
	public int getRedius() {
		return this.radius;
		
	}
	public void setRedius(int radius) {
		this.radius = radius;
	}
	
	public void area() {
		System.out.println("area of circle: " + (Math.PI * radius * radius));
	}
		
	}



