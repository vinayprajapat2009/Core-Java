package com.rays.oop.overriding;


public class TestShape  {
	 public static void main(String[] args) {
		
			Circle c1 = new Circle();

			c1.setColor("red");
			c1.setBorderwidth(2);
			c1.setRedius(2);

			System.out.println("color: " + c1.getColor());
			System.out.println("border width: " + c1.getBorderwidth());
			System.out.println("radius: " + c1.getRedius());
			c1.area();
			
			

	}

	}


