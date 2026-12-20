package com.day56.HashSet_CreationDec03;

import java.util.HashSet;
import java.util.Set;

/*
 
 
	Q. ***How do you override the .equals() method in your custom Class.
 
   Note : Practice all methods of Object class methods.
   
   DownCasting use during the overiding the equals() method in custom Class when we pass the 'Object' as argument. but when we directly pass the direct 'custom Object' in place of 'Object' as argument, downcasting not required.
    
		 
	Q. What is the Return type of .equals() method and .hashCode() method ?
		
		.equals() method --> 'boolean' return Type
    	.hashCode() method --> 'int' return Type
		
		
		
  Note : Other than String Class, For Custom Class , we must need to override the hashCode() and .equals() methods in order to satisfy the contract between them to not break hashing based equality for our user-defined classes.

 
 
 */


public class EmployeeWithoutContract {
	
	String name;

	public EmployeeWithoutContract(String name) {
		
		super();
		this.name = name;
	}
	

	// this class without contract of .equals() and hashCode() method i.e not overrridden here.
		
	
}

class Driver2{
	
	public static void main(String[] args) {
		
		EmployeeWithoutContract e1 = new EmployeeWithoutContract("Rakeeb"); 
		EmployeeWithoutContract e2 = new EmployeeWithoutContract("Rakeeb");
		
		System.out.println(e1.equals(e2)); // false --> e1 and e2 Objects are meaningfully not same coz it is custom Class and .equals() method is not overridden. (Here equals() will call 'Object' Class' coz we dont have any equal method in our Employee Class)
	
		
//		.equals() --> reference comparison for two Objects except 'String Class' where content comparison.
//		 ==   --> It always compare the reference of two Obejects even for String Class Objects.class 
		
		String p1 = new String("Priyanshu");
		String p2 = new String("Priyanshu");
		
		System.out.println(p1.equals(p2)); // true --> p1 and p2 Objects are meaningfully same coz String Class already overridden the .equals() method in it. (Here equals() will call 'String' Class')
		
		
		
		
		// Now, We defining the HashSet with our Custom Type ie 'Employee' Type -
		Set<EmployeeWithoutContract> empSet = new HashSet<EmployeeWithoutContract>();
		
		empSet.add(e1);
		empSet.add(e2);
		
		System.out.println(empSet.size()); // 2 coz Hashcode will be different for e1 and e2.
		

//		 Note : Since, we are not mainting the contract between two Objects so we may see HashSet will not behave as it expected like uniqueness will be not there and will be not may achive the 0(1) time Complexity as we see above.
		

		
	}
	
}
