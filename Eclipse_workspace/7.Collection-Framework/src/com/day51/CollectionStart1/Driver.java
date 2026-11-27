package com.day51.CollectionStart1;

import java.util.ArrayList;

/*
 
 
 
 Collection Interface -----> List(Duplicate and Maintain the Order) : I want to store duplicate or data may be duplicate and want to maintain order of insertion. Then we will use 'List Interface'. and We will use one of its class. e.g : ArrayList and LinkedList
 
 
 				   			 Set(No Duplicate and No Order) : We will maintain the uniqueness.
 			
 
 # ArrayList : -
 
 Array(fix in size) --> Static Array  --> We can not change the size of array once it is declared.
 ArrayList --> Dynamic Array
 			   Data can be added in run-time. e.g : Command line Arguments
 			   ArrayList will increase the capacity by 50% in compare with previous size of ArrayList when once size is full.
 			   
 Array and ArrayList always use continous memory location.
 
 Note : If there is not enough contiguous memory available in the heap or RAM when allocating an array (or when an ArrayList needs to resize its underlying array), the allocation fails and throws an out-of-memory error or returns a null pointer, even if the total free memory scattered across the system is larger than what you requested.
 
 */
public class Driver {

	public static void main(String[] args) {
		
		//Default capacity of ArrayList when we dont assign any value to ArrayList Constructor : 10 size(0th - 9th Index byDefault)
		ArrayList<String> city = new ArrayList<String>(); //This will grow dynamically.
			
		System.out.println("City size : "+city.size());

		city.add("Kolkata"); //Size occupie till 10 Item(0 to 9th index)
		city.add("Delhi");
		city.add("Banagalore");
		city.add("Asam");
		city.add("Delhi");
		
		city.add("Kolkata");
		city.add("Delhi");
		city.add("Banagalore");
		city.add("Asam");
		city.add("Delhi");
		
		//Adding 11th element to see that, ArrayList size increase by its original size by 50% -
		city.add("Pune"); // Size increased to 15 element max occupie now(ie 0 index to 14th index now)
		
		System.out.println("City size : "+city.size());
		System.out.println("Cities : "+city);



	}

}
