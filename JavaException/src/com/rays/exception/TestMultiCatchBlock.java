package com.rays.exception;

public class TestMultiCatchBlock {
	public static void main(String[] args) {
		
		String name = "Rays";
		
		try {
			System.out.println(name.length());
			System.out.println(name.charAt(5));
			
		}catch(NullPointerException e) {
			System.out.println("excaption 1: " + e.getMessage());
			
		}catch(IndexOutOfBoundsException e) {
			System.out.println("exception 2:" + e.getMessage());
		}
	}

}
