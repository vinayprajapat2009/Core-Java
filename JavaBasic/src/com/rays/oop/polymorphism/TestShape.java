package com.rays.oop.polymorphism;

public class TestShape{
	
	
	public static void main(String[] args) {
		
		Shape s1 = new Circle();
		
		Circle c = (Circle) s1;
		
		c.setRedius(2);
		
		System.out.println("c.Redius: " + c.getRedius());
		c.area();
		
		System.out.println("------------");
		
		Shape s2 = new Rectangle();
		  
		Rectangle r = (Rectangle) s2;
		
		r.setLength(2);
		r.setWidth(2);
		
		System.out.println("r.length: " + r.getLength());
		System.out.println("r.Width: " + r.getWidth());
		r.area();
		
		System.out.println("-----------");
		
		Shape s3 = new Triangle();
		
		Triangle t = (Triangle) s3;
		
		t.setBase(3);
		t.setHeigth(4);
		
		System.out.println("t.Base: " + t.getBase());
		System.out.println("t.heigth: " + t.getHeigth());
		t.area();
		
		
		
	    
		
	}

}
