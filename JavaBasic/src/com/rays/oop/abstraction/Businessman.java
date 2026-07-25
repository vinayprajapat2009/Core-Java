package com.rays.oop.abstraction;

public class Businessman extends Person implements Richman , SocialWorker {

	@Override
	public void HelptoOther() {
      System.out.println("HelpToOther");		
	}

	@Override
	public void earnMoney() {
     System.out.println("earnMoney");
     
	}

	@Override
	public void Donation() {
     System.out.println("Donation");		
	}

	@Override
	public void party() {
     System.out.println("party");		
	}

}
