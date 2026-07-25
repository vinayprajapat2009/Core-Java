package com.rays.oop.abstraction;

public class Triangle extends Shape{

	  private int higth;
	  private int base;
	public int getHigth() {
		return higth;
	}
	public void setHigth(int higth) {
		this.higth = higth;
	}
	public int getBase() {
		return base;
	}
	public void setBase(int base) {
		this.base = base;
	}
	@Override
	public void area() {
         System.out.println(higth * base );		
	}
	  
	
}
