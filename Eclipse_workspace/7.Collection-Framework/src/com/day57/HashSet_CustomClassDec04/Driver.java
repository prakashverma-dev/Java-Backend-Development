package com.day57.HashSet_CustomClassDec04;

import java.util.HashSet;

/*
 		
Note : -
	
 		To Check the duplicacy : Firstly Check the hashCode of two Objects,
 		
 		 	 > if different hashCodes --> No Duplicate objects(No need to check equals() further and Objects get seats to differerent bucket index as per calculation )
 			 > if same hashCodes(hash Collision) --> checks .equals() method further,
 			 													if results true : means duplicate Objects was there and not added to that bucket index, falls under hash Collision condition but element dont get added.
 			 
 			 													if results false : means Objects are different and get added to new node to singly LinkeList to that bucket index, falls under hash Collision condition.
 								
 														   								
 		
 		Q1. What will happen when we override only the .hashCode() method but not the .equals() method ?
 		Answer : There will be distingues elements at 0 to 15th index coz of sperate hashcode belongs to seperate index but at any particular index there might be more than one duplicate data can be found and inserted to the singly LinkedList coz we didnt override the .equals() method.
 		
 		 Q2. What will happen when we override only the .equals() method but not the .hashcode() method ?
 		 
 		 Answer : There might be duplicates elements stores at 0 to 15th index coz hashCode for duplucate item will be different so gets different indexes.
 		 
 


Note : In that code, the individual hash codes are added together to combine all the fields of your custom object into a single integer.
In Java, hashCode() must return a single int representing the entire object. Since your custom class has three separate fields (firstName, lastName, and email), each has its own hash code, and adding them merges them into one final number.

Why we combine fields -

• The equals() contract: If two objects are considered equal (e.g., two User objects have the exact same first name, last name, and email), they must produce the exact same hashCode()
 		
 • Hash-based collections: Data structures like HashMap and HashSet use this single integer to decide which memory "bucket" to store your object in for fast lookups.

	
	
 		




 */

public class Driver {

	public static void main(String[] args) {

		Customer c1 = new Customer("Prakash", "Verma", "pk@gamil.com");
		Customer c2 = new Customer("Shravya", "Dey", "sd@gamil.com");
		Customer c3 = new Customer("Subham", "Kumar", "sk@gamil.com");
		
		//One more customer came(Which is duplicate) -
		Customer c4 = new Customer("Prakash", "Verma", "pk@gamil.com"); // All Three fields same with c1 object ==> duplicate Object 

		
		//To Stores all customs(10k) in memory in HAshSet -
		HashSet<Customer> customerSet = new HashSet<Customer>();
		
		customerSet.add(c1);
		customerSet.add(c2);
		customerSet.add(c3);
		customerSet.add(c4);
		
		System.out.println(customerSet.size()); // 4 (before Ovveriding the hashCode() and equals() methods)
		
		//Let's check -
		System.out.println(c1.equals(c4)); // false (before Ovveriding the equals() method) -->coz it compares the reference address of c1 and c4 which is different. We need to ovveride the .equals() method in our custom Class with making it compare not the reference but compare the both objects each fields -->check in Customer Class.
		
		System.out.println(c1.hashCode() + " , "+c4.hashCode()); // 2060468723 , 112810359 --> different hashCodes (before Ovveriding the hashCode() method)
		
																// 1135735877 , 1135735877  --> Same hashcodes (after overiding the hashCode method)
		
		
		
		
		
		
		
		//For See, String Class -
		System.out.println("------For String Class------");
		String name1 = "Prakash";
		String name2 = "Prakash";
		
		System.out.println(name1.equals(name2)); // true --> String Class already ovverriden this method to compare only the fields or contents.
		System.out.print(name1.hashCode() + " , "+ name2.hashCode()); // 1342439722 , 1342439722 --> Same coz String Class already ovverriden this method to return the same hashCode for same fields names.
		
		
	}

}
