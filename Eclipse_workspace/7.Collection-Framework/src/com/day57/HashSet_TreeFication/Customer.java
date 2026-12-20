package com.day57.HashSet_TreeFication;



public class Customer {
	
	String firstName;
	String lastName;
	String email;
	
	
	public Customer(String firstName, String lastName, String email) {
		
		super();
		this.firstName = firstName;
		this.lastName = lastName;
		this.email = email;
	}
	
	

	@Override
	public int hashCode() {
		
		return 24243353; //we are forcing same hashCode for all the Objects insrrted to hashSet for to see HAsh Collsion at some particular index.
	}
	

}
