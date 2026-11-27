package com.day50.CollectionStart;

import java.util.ArrayList;

/*
 * 
 Collection Framework : T
 
 Memory (HEAP, STack) : Temporary area to store data. After we close our application our data will be lost.
 
 Database(JDBC) : TO store the data permanently. After we close our application our data will be still stored.
 
 Array : It act as container or box which holds one type of data to store. Ex: Integer data
 
 It is used to organize the data.
 It is used to group to similar data type.
 IT is used to easy to access and process the stored data.
 We will use array when we know size of the data.
 Array we will use when we know size of input beforehand.
 
 
 Array Limitation : -
 
 Array is fixed in size (limitation) --> size is decided at the time of compilation.
 You can not add items in run-time in Array.
 size is need to decied before the compilation of code (array limitation)
 If data size is matters i.e get varies/changed --> Array is not right data type.
 Array is static in nature by default.
 Limited functionality (add, delete, read)
 
 
 # Collection Framework : To overcome the Array limitation. It is also allow developer to store the data and then process it -
 
 Framework : Common features will be present and needed for all java application.
 
 
 # List : -  Allow Duplicates, Insertion and read will be Ordered, Allow multiple nulls.
 
	 a) ArrayList : Flexible in size 
	 b) LinkedList
 
 
 # Array List Syntax -
 
 
 ArrayList<E>  --> E (type of data eg: String, int)
 
 
 
 
 */
public class Driver {

	public static void main(String[] args) {
		
		//1. storing price i.e data : container or box which holds integer value-
		int price[] = {500, 60, 5000, 2334, 2323, 454, 20, 8000, 323, 123}; // stored in HEAP(memory)
		int price1[] = new int[10]; // It can hold max 10 price only --> fixed in size and during runtime we can not change
		                            // If you have 12 prices and then when we want to change --> you need to recreate
		
		
		//2. Process : find the price value above 1000 -
		for(int i = 0; i<price.length; i++) {
			
			int currentPrice = price[i]; 
			
			if(currentPrice > 1000) {
				
				System.out.println(currentPrice);

			}
		}
		
		
	}

}


class ArrayListExample1{
	
	
	public static void main(String[] args) {
		
		//Creating container which will hold something(objects) -
		ArrayList<String> learners = new ArrayList<String>();
		
		//Storing learners data in Array List -
		learners.add("Prakash");
		learners.add("Rohit");
		learners.add("Prakash");
		learners.add("Shravya");
		learners.add(null);
		learners.add("Shweta");
		learners.add(null);
		learners.add("Deva");
		learners.add("Guatam");
		learners.add("Shravya");
		learners.add(null);
		
		//Reading the data from container(ArrayList) -
		System.out.println(learners);
	}
	
	
}
