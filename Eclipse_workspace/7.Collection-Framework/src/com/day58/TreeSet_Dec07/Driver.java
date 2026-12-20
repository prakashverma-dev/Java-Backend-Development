package com.day58.TreeSet_Dec07;

import java.util.Set;
import java.util.TreeSet;

/*
 
TreeSet --> Requirement : What if I want to store elements in sorted Order(ascending order) with no duplicacy.

It is internally backed by TreeMap. when we perform set.add("BLR") --> set.put("BLR", "PRESENT");

TreeSet Class implements the 'Set' Interface.


TreeSet Provides Sorting but No Hashing of elements.

Note : Here is not Hashing, so no role of hashCode() method.

TreeSet maintain the uniqueness i.e No duplicacy element with O(Log N) Time Complexity.
TreeSet doesn't allow any 'null' value, It will throw an Exception as 'Null Pointer Exception'.

Time Complexity of TreeSet is O(LogN) coz it uses the Balaced Tree to store elements and sort it.



TreeSet keeps its elements sorted automatically bydefault in ascending order for numbers and Alphabetically(as It compares the ASCII value, 65 is the ASCII value fo A).



TreeSet is a collection that stores unique elements in sorted order.

TreeSet doesnot have any Capacity and No Hashing.


treeSet.add("BLR") --> It adds the elements with natural sorting with O(LogN) time Complexity also same for Loop up and getting an element from TreeSet.


# How TreeSet Works To Sort Elements Internally without using hashing :-

There is Interface called 'Comparable', It has compareTo() method which has to be implemented by those classes who will use it via implements.


compareTo() method compare two strings  --> It compares the first string with next string if small prev, It gives -1 and if large prev gives +1 and if both equal gives 0.  


A < B --> -1  ; A small and B LArger
A > B --> +1 ;  A larger and B small
A = B --> 0 ; Both same

A is prev value
B is next value


compareTo() method has int return Type.




500 elements are There. Need to find an element -->

Tree Set --> O(Log N) --> 250 element needs to scan
Hash Set --> O(1) --> 1 element needs to scal --> Fast








Note : Whenever 'hash' word comes -

HashSet, 
LinkedHashSet

HashMap, 
LinkedHashMap

For These four classes, All Core Functionality will be same.

> Hash Collision Concept
> Bucket Index Calculation
> Randomness stores data coz bucket index calculation.
> Time Complexity to search an Element will O(1) without Hash Collision.
> Capacity Size Same 16 etc.
> Treeify and Un-Treeify Features
> Re-Hashing Calculation Remain Same
> ThreeShold remain Same
 
 
 
 Q. What will happen when we will add the custom Object to TreeSet ?

 
 */
public class Driver {
	
	public static void main(String[] args) {
		
		
		Set<Integer> mynum = new TreeSet<Integer>();
		
		mynum.add(12);
		mynum.add(4);
		mynum.add(4);
		mynum.add(9);
		mynum.add(10);
		mynum.add(1);
		mynum.add(0);
		mynum.add(23);

		System.out.println(mynum);
		
		Set<String> myset = new TreeSet<String>();//  O(logN) Time Complexity for TreeSet. coz Searching space get reduced to 50% down each step.
		
		myset.add("XYZ");
		myset.add("BLR");	
		// "XYZ" compare "BLR" --> +1 as XYZ is bigger than BLR	 
		
		myset.add("BLR"); // No Duplicate allowed.
		myset.add(null); // will throw an Exception as 'Null Pointer Exception'
		myset.add("DEL");
		myset.add("PUN");
		myset.add("CH");
		myset.add("ABC");
		myset.add("ABCD");
		myset.add("HYD");
		
		//compareTo() method --> 0 --> Duplicates
		//Zero --> same
		myset.add("Bangalore");
		myset.add("Bangalore");
		
		//compareTo() method --> -ve 
		// -ve --> First one is smaller(What we need)
		myset.add("Bangalore");
		myset.add("Bang");
		
		//compareTo() method --> +ve 
		// +ve --> First one is larger
		myset.add("Bangalore");
		myset.add("Bangalorea");
		
		System.out.println(myset);
		
	}

}
