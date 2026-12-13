package com.day52.ArrayListTimeComplex__Nov26;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class MoreMethods {

	public static void main(String[] args) {

		List<String> cars = new ArrayList<String>();
		
		cars.add("Volvo");
	    cars.add("BMW");
	    cars.add("Ford");
	    cars.add("Mazda");
	    
	    System.out.println(cars); // [Volvo, BMW, Ford, Mazda]
	    
		//i. addAll() : Add a collection of items to the list -
	    
//	    String[] moreCars = [];
	    
//	    cars.addAll(moreCars);
	    
	    
	  //i. sort() : sort the list with passing a comparator logic inside it -
		
		cars.sort(null);
		
		System.out.println(cars);
		
		List<Integer> nums = new ArrayList<Integer>();
		
		nums.add(34);
		nums.add(34);
		nums.add(22);
		nums.add(54);
		nums.add(-12);
		nums.add(10);
		nums.add(199);
		nums.add(118);
		nums.add(8);
		
//		nums.sort(null); // Bydefault sort in ascening order, if we pass 'null'
//		nums.sort( (a, b) -> { return -1 * a.compareTo(b); } ); //To sort in descending order.
		
//		OR, using 'Collections' Class have sort() method - 
		
		Collections.sort(nums);
		Collections.reverse(nums);
		
		System.out.println(nums);
		
	}

}


