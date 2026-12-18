package com.day56.HashSet_CreationDec03;

import java.util.HashSet;
import java.util.Set;

/*
 
 
//	Q. ***How do you override the .equals() method in your custom Class.
 
   Note : Practice all methods of Object class methods.
   
   Downcasting use during the ovveriding the equals() method in cstom Class when we pass the 'Object' as argument. but when we pass the direct direct class we dont need to downcast.
		
//		Q. What is the Return type of '.equals() and .hashCode() ?
		
//		.equals() --> boolean
//		.hashCode() --> int
		
		
//		Note : Other than String Class, For Custom Class , we must need to override the hashCode() and .equals() methods in order to satify the contract between them to not break hashing based equality for our user-defined classes.
		
		
//		Note : If Hash Collision happen more than 8 times at a perticular index, linkedList converted to Balanced Tree, this feature introduced in JAVA8, it called as Treeify.
		
//Treeify/Treefication : If at pertidcular index and minimum capacity is 64 and above, If I am forcing the Hash collision more than 8 times at tht index, then existing LinkedLIst at perticaular index will get converted to Balanced Tree.
		
// Un-Treefication : when Hash Collision reduced below 8 to 6 then Balanced Tree get converted back to Linked List.e
/// 
 
 
 
 
 
 */
public class Employee {
	
	String name;

	public Employee(String name) {
		
		super();
		this.name = name;
	}
	
//	 Note : Since, Ideally Both Content 'Rakeeb' and 'Rakeeb' is same so we need to make sure it is meaningfully same or equal in order to follow the contract between .equals and hashCode. It is done by overriding the parent Object Class's equal method in our custom Employee Class -
	@Override
	public boolean equals(Object obj) {
		
		// will write my custom logic
		
		return false;
	}
		
	
}

class Driver2{
	
	public static void main(String[] args) {
		
		Employee e1 = new Employee("Rakeeb"); 
		Employee e2 = new Employee("Rakeeb");
		
		System.out.println(e1.equals(e2)); // false --> e1 and e2 Objects are meaningfully not same coz it is custom Class and .equals() method is not overridden. (Here equals() will call 'Object' Class' coz we dont have any equal method in our Employee Class)
		
//		.equals() --> reference comparison for two Objects except 'String Class' where content comparison.
//		 ==   --> It always compare the reference of two Obejects even for String Class Objects.class 
		
		String p1 = new String("Priyanshu");
		String p2 = new String("Priyanshu");
		
		System.out.println(p1.equals(p2)); // true --> p1 and p2 Objects are meaningfully same coz String Class already overridden the .equals() method in it. (Here equals() will call 'String' Class')
		
		
		
		
		// Now, We defining the HashSet with our Custom Type ie 'Employee' Type -
		Set<Employee> empSet = new HashSet<Employee>();
		
		empSet.add(e1);
		empSet.add(e2);
		
		System.out.println(empSet.size()); // 2 coz Hashcode will be different for e1 and e2.
		

//		 Note : Since, we are not mainting the contract between two Objects so we may see HashSet will not behave as it expected like uniqueness will be not there and will be not may achive the 0(1) time Complexity as we see above.
		

		
	}
	
}
