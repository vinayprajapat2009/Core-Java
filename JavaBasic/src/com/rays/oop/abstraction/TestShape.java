package com.rays.oop.abstraction;

public class TestShape {
	
	public static void main(String[] args) {
		  
		Shape s = new Circle();
		  
		 Circle c = (Circle) s;
		
		 c.setRedius(2);
		 c.area();
		   
		 System.out.println("--------");
		 
		 Shape s1 = new Rectangle();
		 
		 Rectangle r = (Rectangle) s1;
		   
		 r.setLength(2);
		 r.setWidth(4);
		 r.area();
		 
		 System.out.println("---------");
		   
		 Shape s2 = new Triangle();
		 Triangle t = (Triangle) s2;
		 
		 t.setBase(2);
		 t.setHigth(3);
		 t.area();
		 
		 
	}
}
