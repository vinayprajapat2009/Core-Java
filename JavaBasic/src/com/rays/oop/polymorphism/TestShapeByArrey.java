package com.rays.oop.polymorphism;

public class TestShapeByArrey {
	
	public static void main(String[] args) {
		
		Shape[] s =  new Shape[3];
		
		s[0] = new Circle();
		s[1] = new Rectangle();
		s[2] = new Triangle();
		   
		Circle c = (Circle)s[0];
		  
		c.setRedius(2);
		
		System.out.println("c.redius: " + c.getRedius());
		c.area();
		
		System.out.println("---------");
		
		Rectangle r = (Rectangle)s[1];
		
		r.setLength(2);
		r.setWidth(4);
		
		System.out.println("r.length: " + r.getLength());
		System.out.println("r.width: " + r.getWidth());
		r.area();
		
		System.out.println("----------");
		
		Triangle t = (Triangle)s[2];
		
		t.setBase(2);
		t.setHeigth(4);
		
		System.out.println("t.Base: " + t.getBase());
		System.out.println("t.Heigth: " + t.getHeigth());
		t.area();
		
		
		
	}

}
