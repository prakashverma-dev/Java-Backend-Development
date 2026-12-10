package com.day58.LinkedHashSet_Dec07;

import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.TreeSet;

/*
 * 
 Set :-
 
- HashSet --> Unique and Unordered(coz to get O(1) time complexity as unordered so randomly we get the the item rather dependent upon  the previous and next location)

- LinkedListHashSet -->

Requirement : TO store unique element and maintain order of Insertion Order, we use LinkedHashSet Class -

All functionality will be same.(LinkedList + HashSet)
LinkedHashSet is using LinkedList to maintain the order



- TreeSet -->

Requirement : What if I want to sort an elements.

Here is not Hashing, so no role of HashCode.

Time Complexity of TreeSet is O(LogN).

To maintain the Sort Order (Alphabetically), we will use TreeSet class.

TreeSet doesnot allow null, It gives exception.

How TreeSet Works :-

Interface --> Comparable --> compareTo() method does it job to compare two strings  --> It compares the first string with next string if small prev gives -1 and if large +1.

A > B --> -1
B > A --> +1
A = B --> 0

A is prev value
B is next value



500 elements are There. Need to find an element -->

Tree Set --> O(Log N) --> 250 element needs to scan
Hash Set --> O(1) --> 1 element needs to scal --> Fast


Q. What will happen when we will add the custom Object to TreeSet ?



Note : Whenever 'HASH' word comes --> All below functionality will be same -

HashSet
LinkedHashSet
HashMap
LinkedHashMap


 */

// LinkedHashSet Example -
public class Driver {

	public static void main(String[] args) {
		
		Set<String> myset = new LinkedHashSet<String>();
		
		myset.add("PUNE1");
		myset.add("PUNE2");
		myset.add("PUNE3");
		myset.add("PUNE4");
		myset.add("PUNE5");
		myset.add("PUNE6");
		myset.add("PUNE7");
		myset.add("PUNE8");
		
		System.out.println(myset);
		
		int index = 0;
		for (String item : myset) {
		    System.out.println(index + ": " + item);
		    index++;
		}

	}

}

//TreeSet Example -
class Driver1 {
	
	public static void main(String[] args) {
		
		Set<String> myset = new TreeSet<String>();
		// O(logN) Time Complexity for TreeSet. coz for 10 inputs output increase once.
		
		myset.add("XYZ");
		myset.add("BLR");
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
		// -ve --> First one is smaller
		myset.add("Bangalore");
		myset.add("Bang");
		
		//compareTo() method --> +ve 
		// +ve --> First one is larger
		myset.add("Bangalore");
		myset.add("Bangalorea");
		
		System.out.println(myset);
		
	}
	
}
