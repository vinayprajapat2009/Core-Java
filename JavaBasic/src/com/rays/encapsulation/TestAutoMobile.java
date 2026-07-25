package com.rays.encapsulation;

public class TestAutoMobile {
	
	public static void main(String[] args) {
		
		AutoMobile m1 = new AutoMobile();
		
		m1.setColor("red");
		m1.setSpeed(160);
		m1.setMake("mahindra");
		
		System.out.println("m1.color: " + m1.getColor());
		System.out.println("m1.Speed: " + m1.getSpeed());
		System.out.println("m1.Make: " + m1.getMake()); 
		
				
	}


}
