package com.day54.SetInterface_Dec01;

import java.util.HashSet;

/*
 List Interface ---> Ordered and Duplicates Allowed
 					 
 					 ArrayList
 					 LinkedList
 
 
 
 What if I want to store unique elements -
 ArrayList ? LinkedList ?
 
 Set Interface ---> To store Unique Elements and no duplicates Elements.
 					Insertion order is not maintained in HashSet typically. Hence It is typically unordered but could be ordered in case of using LinkedHashSet and TreeSet.
 
 We have These Classes implemented from 'Set Interface' -
 
    -> HashSet : Unordered, In order to achieve Best Time Complexity O(1).
	-> LinkedHashSet
	-> TreeSet


The Set interface is part of the Java Collections Framework and is used to store a collection of unique elements.

Unlike a List, a Set does not allow duplicates, and it does not preserve the order of elements (unless you're using TreeSet or LinkedHashSet)


# Common Set Methods :-

add()	--> Adds an element if it's not already in the set
remove()	--> Removes the element from the set
contains() -->	Checks if the set contains the element
size() -->	Returns the number of elements
clear() -->	Removes all elements


# List    			 vs				Set
Allows duplicates			Does not allow duplicates
Maintains order				Does not guarantee order
Access by index				No index-based access


	
# HashSet : It is implemented from 'List INterface' so all List Interface methods can be used here with HashSet Class methods.


# To Create HAshSet : -

import java.util.HashSet; // Import the HashSet class from java.util package

	Set<String> cars = new HashSet<String>();
	
	OR,
	
	HashSet<String> cars = new HashSet<String>();

Since, 'HashSet' Class is implemented from the Parent 'Set Interface', we can create the Object of HashSet Class using 'Set Instance as well'.

Now you can use methods like add(), contains(), and remove() to manage your collection of unique elements.

# Qualities of HashSet : i. It doesnt allow any duplicates.
						ii. It does not maintain any Order of insertion i.e Unordered in Nature.
					   iii. It could allow only one 'null' element to insert coz duplicate not allowed and second null get discarded.
					   


#
 
 Why elements are not in ordered manner in set Collection?
 
 Answer : They wanted to achieve O(1) BEST T.C and also uniqueness of elements.

 
 To avoid Duplicates, General Approach :  Add an element, before adding we will check all elements one by one if element is already present or not, if not present entirely then we could ADD else No.
 Hence, TC : O(N) 
 
 But, HashSet, They achieved the O(1) T.C for searching an element in HASHSET, but In Result they are getting unordered element from achieving this.
 




 
 Answer : To achieve the O(1) time complexity rather O(N). 
 
 Suppose, When we add an element, It should go to any fixed index bases on input provided -
 
 BLR --> 3rd Index
 Chennai --> 7th 
 
 Based on inputs(elements), we decide the index, on which it would go to seat.
 
 
 
 Concept of Hashing : - There is method called hashCode() present in 'Object Class'.
 						hashCode() method always return an integer value(+ve, -ve )
 						All Java Object we have and we create custom Objects will be have the hashCode() method by-default from 'Object Class'.
 						
 Note : Ideally, Every Object in java have unique hardCode.
 						
 "BLR".hashCode()  ---> -2433442(Integer)
 
 
 String city1 = "BLR";
 String city2 = "BLR";
		 
int city1Hash = city1.hashCode(); //
int city2Hash = city1.hashCode(); //


 Here, FOR "BLR" In Java if it is same i.e fixed we get same HashCode cross all systems until hashcollison happened somewhere.
 
 On basis of this hashcode, we can calculate the index for this to seat -
 
 
 
 
 
 
 
 
 
 
 
 
 Every Object of java, got the hashcode which is an integer(+ve or -ve).
 JVM generates the hashcode for each object and hashcode() method present in Object class.
 
 # A + B = C --> If A and B are alwasy same --> Result will be same.
 
 A(HashCode of an Object) and B(Capacity of HashSet ) are fixed ---> then fixed index
 
 Either A or B changes, then index will also get changed.
 
 
 
 # Shift + delete = complete Row Delete
   Shift + home = select line to the left of the cursor
   Shift + end = select line to the right of the cursor
   
   alt + backspace = delete complete line from current cursor to the left
   alt + delete = delete complete line from current cursor to the right
 
 */

class Person{
	
	
}
public class Driver {

	public static void main(String[] args) {
		
	
		//Default capacity of HashSet : 16(0 - 15th index) -
		HashSet<String> myset = new HashSet<String>();
		myset.add("BLR");
		myset.add("CH");
		myset.add("BLR");
		myset.add("DEL");
		myset.add("DEL");
		myset.add(null); // allow only one null as unique elementns
		myset.add(null);
		myset.add("PUN");
		myset.add("CHD");
		
		System.out.println(myset);
		
//		# HashCode Concept  -
		
		String city1 = "BLR";
		String city2 = "BLR"; // Each java object have .hashCode() method inbuilt from rooted 'Object Class'.
		
		String city3 = "Blr"; // Java CaseSensitive so result different hashcode.

		//Let's see hashCode of city1 Object and city2 Object -
		int city1Hash = city1.hashCode();  // 65864
		int city2Hash = city2.hashCode();  // 65864 -> If Object("BLR")  is same hashcode will same accross systems.
		int city3Hash = city3.hashCode();  // 66888  --> Different hashcode for each Object
		
//		# How Index determined  - 
		
		String city4 = "Chennai"; 
		String city5 = "Chennai";  
		

		int city4Hash = city4.hashCode();  // -1887669656 ---> applied some formula -->get suppose 9th index 
		int city5Hash = city5.hashCode();  // -1887669656 ---> applied some formula -->get suppose 9th index
		
//		Note : Each Object have unique HashCode given by Java. 
		
		
		System.out.println(city1Hash); // 65864
		System.out.println(city2Hash); // 65864
		System.out.println(city3Hash); // 66888
		
		System.out.println(city4Hash); // -1887669656
		System.out.println(city5Hash); // -1887669656

		
		
		
		//For Custom Class 'Person', Let's create object of this, to see hAshcode-
		Person p1 = new Person();		
		System.out.println(p1.hashCode()); // 2060468723 got the HashCode
		
		//Let's create another Object -
		Person p2 = new Person(); // Both Objects p1 and p2 are different object created in HEAP MEMORY.
		System.out.println(p2.hashCode()); // 622488023

//		# Note : To indentify the two objects are same or not in HEAP Memoyr created, we can verify using .equals() method only for String Objects.
		
		
		
		
	
	}

}
