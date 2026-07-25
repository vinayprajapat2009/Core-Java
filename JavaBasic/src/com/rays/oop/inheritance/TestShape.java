package com.rays.oop.inheritance;

public class TestShape {
	
	public static void main(String[] args) {
          System.out.println("----Circle----");
          
          Circle c = new Circle();
          
          c.setBorderwidth(2);
          c.setColor("red");
          c.setRedius(2);
          
          System.out.println("c.Borderwidth: " + c.borderwidth);
          System.out.println("c.color: " + c.color);
          System.out.println("c.redius: " + c.getRedius());
          c.area();
          
          System.out.println("----Rectangle----");
          
          Rectangle r = new Rectangle();
          
          r.setBorderwidth(4);
          r.setColor("blue");
          r.setLength(4);
          r.setWidth(2);
          
          System.out.println("r.borderwidth: " + r.getBorderwidth());
          System.out.println("r.color: " + r.getColor());
          System.out.println("r.length: " + r.getLength());
          System.out.println("r.width: " + r.getWidth());
          r.area();
          
          System.out.println("----Triangle----");
          
          Triangle t = new Triangle();
          
          t.setBorderwidth(2);
          t.setColor("blace");
          t.setBase(4);
          t.setHeigth(4);
          
          System.out.println("t.borderwidth: " + t.getBorderwidth());
          System.out.println("t.color: " + t.getColor());
          System.out.println("t.base: " + t.getBase());
          System.out.println("t.heigth: " + t.getHeigth());
          t.area();
          
          
		
	}

}
