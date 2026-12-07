package com.day54.SetCollection;

import java.util.HashSet;

/*
 List Interface ---> Ordered and Duplicates Allowed
 					 
 					 ArrayList
 					 LinkedList
 
 
 
 What if I want to store unique elements -
 ArrayList ? LinkedList ?
 
 Set Interface ---> To store Unique Elements and no duplicates Elements.
 					Insertion order is not maintained.
 
			 		HashSet : Unordered, In order to achieve Best Time Complexity O(1).
			 		LinkedHashSet
			 		TreeSet
 
 Why elements are not in ordered manner in set Collection?
 
 Answer : To achieve the O(1) time complexity rather O(N). 
 
 Suppose, I want to add an element 
 
 Every Object of java, got the hashcode which is an integer(+ve or -ve).
 JVM generates the hashcode for each object and hashcode() method present in Object class.
 
 # A + B = C
 
 A(HashCode of an Object) and B(Capacity of HashSet ) are fixed ---> then fixed index
 
 Either A or B changes, then index will also get changed.
 
 */

class Person{
	
	
}
public class Driver {

	public static void main(String[] args) {
		
	
		
		
		String city1 = "BLR";
		String city2 = "Chennai"; // Hashcode --> -1887669656(suppose 9th index occupied) -- do some operation on it
		String city3 = "CHENNAI"; // Java CaseSensitive so different hashcode.
		System.out.println(city1.hashCode()); // 65864
		System.out.println(city2.hashCode()); // -1887669656
		System.out.println(city3.hashCode()); // 1460627048
		
		//Lets create object -
		Person p1 = new Person();
		Person p2 = new Person(); // Both are different object in HEAP MEMORY.
		
		System.out.println(p1.hashCode()); // 2060468723
		System.out.println(p2.hashCode()); // 622488023
		
		//Default capacity of HashSet : 16(0 - 15th index) -
		HashSet<String> myset = new HashSet<String>();
		myset.add("BLR");
		myset.add("CH");
		myset.add("BLR");
		myset.add("DEL");
		myset.add("PUN");
		myset.add("CHD");
		
		System.out.println(myset);
	}

}
