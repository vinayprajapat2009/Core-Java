package com.rays.oop.overriding;

public class TestShape2 {
	public static void main(String[] args) {
	    System.out.println("-----Circle-----");
		Shape s1 = new Circle() ;
		
		Circle c = (Circle) s1;
		c.setColor("red");
		c.setBorderwidth(2);
		c.setRedius(2);

		System.out.println("color: " + c.getColor());
		System.out.println("borderwidth: " + c.getBorderwidth());
		System.out.println("radius: " + c.getRedius());
		c.area();
		
		System.out.println("-----Triangle-----");
		
		Shape s2 = new Triangle();  
		
		Triangle t = (Triangle) s2;
		
		t.setColor("blue");
		t.setBorderwidth(4);
		t.setBase(3);
		t.setHeigth(4);
		
		System.out.println("t color: " + t.getColor());
		System.out.println("t borderwidth: " + t.getBorderwidth());
		System.out.println("t base: " + t.getBase());
		System.out.println("t Heigth: " + t.getHeigth());
		t.area();
		
		System.out.println("-----Rectangle-----");
		
		Shape s3 = new Rectangle();
		
		Rectangle r = (Rectangle) s3;
		  
		r.setColor("yello");
		r.setBorderwidth(3);
		r.setLength(4);
		r.setWidth(4);
		
		System.out.println("r color: " + r.getColor());
		System.out.println("r borderwidth: " + r.getBorderwidth());
		System.out.println("r length: " + r.getLength());
		System.out.println("r width: " + r.getWidth());
		r.area();
		
		
		
		
}

}