package com.rays.encapsulation;

import java.util.Date;

public class person {
	
	private String name;
	private String adresss;
	private Date dob;
	
	public String getname() {
		return this.name;
		
	}
	 public void setname(String name) { 
		 this.name = name;
	 }
	  public String getaddress() {
		  return this.adresss;
		  
	  }
	  public void setaddress(String address) {
		  this.adresss = address;
	  }
	   public Date getdob() {
		   return this.dob;
	   }
	    public void setdob(Date dob) {
	    	this.dob = dob;
	    }
	    
	    public int getAge(Date dob) {

			Date now = new Date();

			int age = now.getYear() - dob.getYear();

			return age;

	    }

}
