package com.rays.oop.polymorphism;


public class Triangle  extends Shape{
	
	private int base;
	private int heigth;
	public int getBase() {
		return base;
	}
	public void setBase(int base) {
		this.base = base;
	}
	public int getHeigth() {
		return heigth;
	}
	public void setHeigth(int heigth) {
		this.heigth = heigth;
	}
	
	 public void area() {
		 System.out.println("area of Triangle: "  + base * heigth);
		
	}

}
