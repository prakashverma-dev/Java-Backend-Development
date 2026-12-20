package com.day57.HashSet_CustomClassDec04;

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
	
	
	
	//We need to ovveride the .equals() method in our custom Class with making it compare not the reference but compare the both objects each fields - 
	@Override
	public boolean equals(Object obj) {
		
//		Firstly will create object of Customer Class from 'obj' -
		Customer c = (Customer) obj;
		
		return c.firstName.equals(this.firstName) && c.lastName.equals(this.lastName) && c.email.equals(this.email); 
		
	}
	
	
	
	
//	Note : If we only ovverides the .equals() method not hashCode() then we might see from 0th to 15th index there might be duplciates elements as it get allowed to insert accross main 0th to 15th index. To avoid ovveride the hashCode() it returns same hashCode for same field names -
	@Override
	public int hashCode() {
		
		int hash = this.firstName.hashCode() + this.lastName.hashCode() + this.email.hashCode(); // Rather than returning HashCode fro Object reference, returning the combined all three same fields hashCode togther as sum for same fields for differen objects.
		
		return hash;
	}
	

}
