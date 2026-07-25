package com.rays.oop.abstraction;

public class TestBusinessMan {
	public static void main(String[] args) {
		
		 Richman r = new Businessman();
		 
		 r.Donation();
		 r.earnMoney();
		 r.party();
		 
		 System.out.println("----------");
		 
		 SocialWorker s = new Businessman();
		 
		 s.HelptoOther();
		 
	}

}
