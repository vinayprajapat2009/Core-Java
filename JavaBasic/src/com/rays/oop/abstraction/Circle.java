package com.rays.oop.abstraction;

public class Circle extends Shape {
	    
	private int redius;

	public int getRedius() {
		return redius;
	}

	public void setRedius(int redius) {
		this.redius = redius;
	}

	@Override
	public void area() {
      System.out.println(Math.PI * redius * redius);		
	}
	
}
