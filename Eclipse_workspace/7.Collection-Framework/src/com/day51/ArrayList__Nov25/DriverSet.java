package com.day51.ArrayList__Nov25;

import java.util.HashSet;
import java.util.Set;
import java.util.TreeSet;

/*
 
 # Set Interface : -
 
 When we have to store unique elements i,e no duplicates data we want to store.
 
 Set Interface doesnot supports indexing or indexing based accessing or operation.
 
 HashSet :
	 Data stores in HashSet Datastructure is unordered in nature i.e insertion order is not same.
	 
	 Data Stores in HashSet Data-Structure would be not sorted order like acending or decending.
 
 
 TreeSet : 
 	To get the Sorted Values like default in ascending order.
 	Data stores in TreeSet Datastructure is unordered in nature i.e insertion order is not same.

 
 
 */
public class DriverSet {

	public static void main(String[] args) {
		
//i. When we want unique values with No sorting Order Required : use HashSet Class -
		
		Set<Integer> nums = new HashSet<Integer>();
		
		nums.add(5);
		nums.add(50);
		nums.add(5); // can not hold repitate values
		nums.add(1);
		nums.add(1); // can not hold repitate values
		nums.add(7);
		
		System.out.println(nums); //[1, 50, 5, 7]
		
			// No Duplicates allowed
			// Not Ordered
			// Not Sorted means lower to higher nums.

//ii.  To store the elements in sorted order and get it : use TreeSet Class -
		Set<Integer> nums1 = new TreeSet<Integer>();
		
		nums1.add(5);
		nums1.add(50);
		nums1.add(5); // can not hold repitate values
		nums1.add(1);
		nums1.add(1); // can not hold repitate values
		nums1.add(7);
		
		System.out.println(nums1); //[1, 5, 7, 50]
		
			// No Duplicates allowed
			// Not Ordered
			// Sorted means lower to higher nums.
		
	}

}
