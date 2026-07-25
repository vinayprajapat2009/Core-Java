package com.rays.oop.polymorphism;

public class Circle  extends Shape{

	
	private int redius;
	
	public int getRedius() {
		return this.redius;
		
	}
	
	public void setRedius(int redius) {
		this.redius = redius;
		
	}
	
	
	public void area() {
	System.out.println("area of Circle: " + Math.PI * redius*redius);
	
	}
	
}
