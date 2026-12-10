package com.day50.CollectionInterface__Nov23;


import java.util.ArrayList;
import java.util.Deque;
import java.util.List;

/*
 
  
 We used to store data in 'Array' which was Static Array.
 
 Note : Data structures are like supercharged arrays - more flexible and feature-rich than Array DS to work with.


 
 Note : Any Application(Store Data --> Process Data ---> Store Permanently)
 
 
 # Array : To store static data -
 
 //Storing the  integer values in single unit --> act as a container
 int price[] = {500, 60, 5000, 2334, 2323, 454, 20, 8000, 323, 123}; 
 
 Here, It stored in HEAP(memory) as soon as we close the application, data will be lost ---> store in DB(JDBC) for permanent storage.


Memory (HEAP, STack) : Temporary area to store data. After we close our application our data will be lost.
 Database(JDBC) : TO store the data permanently. After we close our application our data will be still stored.
 
 
 Array : It act as container or box which holds one type of data to store. Ex: Integer data
 
 It is used to organize the data.
 It is used to group to similar data type.
 IT is used to easy to access and process the stored data.
 when we know size of the data or, size of input beforehand or length is fixed. We will use array 
 Array Provides the limited functionality i.e less methods to perform over data i.e add, delete, read.
 
 
 Array Limitation : -
 
 Array is fixed in size and static in nature --> size gets decided at the time of compilation and we can not add more elements once array is defined. Ex:
 int products[] = new int[100]; // it can hold max 100 products only

 If you want to add 200 products ---> You need to recreate or re-define again.
 
  We can not expand the Array at run time.
 
 You can not add items in run-time in Array once array is defined.
 
 If data size is matters i.e get varies/changed --> Array is not right data type.
 
 Array is static in nature by default.
 
 
 
 
 
 
 
 # There is Three Terms with Collection :-

Collection API --> It is about concept and theory.
Collection --> It is an Interface 'Collection Interface' Under the Collection Framework.
Collections --> It is a Class 'Collection Class'.
 
 
 
 # Collection Framework : To overcome the Array limitation and limited Functionalities, Java come up with Collection Framework. It allow developer to store and process the data smoothly with more methods inbuilts to process the data .
 
 We can store multiple things at one container with more organize and more power over the Array Data Structure, We use Collection Framework.
 
 Framework : Common functionalities will be present and serving needs for all java application or most of the developers needs. e.g : .add() etc.
 
 From Java 1.2 they re-designed all Collection API related classes. They re-oganised it and given name as 'Collection Framework' which have many in-builts methods to work with.
  
 Think of the Collections Framework as a toolbox. Which have some common public abstract methods like .add(), .size(), isEmpty(), isEquals(), hashCode(), .toArray() etc. which implements by all the classes which have implements them.
 
.toArray()  --> to convert any Collection Framework Class into Array.
.add() --> to add any element to declared any collection's Class.
.forEach() --> to loop over items of any collection's class.
.size() --> method used to check the length or, capacity of any collection's class.

Collection Framework, all classes belongs to java.util packages, so we need to explicitly import it. Earlier mostly classes belongs to java.lang packages which doesnot required to import.
  
 
 Note : Collection Framework all classes works with Objects not the primitive values.

 
 #Collection Framework Hirachechy : -
 
 Collection is a top level Interface -> Under that we have two more sub-Intefaces which extends from Parent 'Collection' Interface i.e List Interface and Set Interface.
 
 Hence, List Interface  --> Ordered collection that allows duplicates
 		Set Interface   --> Collection of unique elements
 		Queue interface 
  
  
 There is another Interface i.e 'Map Interface' which is not from 'Collection Interface'. It is independent Interface and top Level.
 
 Map Interface  --> Stores key-value pairs with unique keys

 
 
 ##Note : - Core Interfaces in the Collections Framework :-
 
Interface	   Common Classes	         Description

List			ArrayList			Resizable array that maintains order and allows duplicates.
				LinkedList			List with fast insert and remove operations and maintains order and allows duplicates.
					
Set				HashSet				Unordered collection of unique elements
				LinkedHashSet		Maintains the order in which elements were inserted and unique elements.
				TreeSet				Sorted set of unique elements (natural order) and unique elements.
				
Map				HashMap				Stores key/value pairs with no specific order
				LinkedHashMap		Maintains the order in which keys were inserted
				TreeMap				Sorted map based on the natural order of keys


 Note : Use List --> classes when you care about order, you may have duplicates, and want to access elements by index.
			
		Use Set --> classes when you need to store unique values only and no duplicates.

		Use Map --> classes when you need to store pairs of keys and values, like a name and its phone number.

 
 
 # List Interface : - List  Allow to stores Duplicates data and Ordered Data i.e Insertion and read will be Ordered.
 			It can allow multiple nulls data.
 
 	The List interface is part of the Java Collections Framework and represents an ordered collection of elements.

	**For List Interface's Classes, You can access elements by their index, add duplicates, and maintain the insertion order.

 There are two Classes implements from List Interface to supports List Interface -
 
	 a) ArrayList Class : Flexible in size but for reading operation i.e with fast random access.
	 b) LinkedList Class : Flexible in size but for insert and remove operations
 
 
 


# Summary :-


 Collection Interface -----> List Interface(Duplicate and Maintain the Order) : I want to store duplicate or data may be duplicate and want to maintain order of insertion. Then we will use 'List Interface'. and We will use one of its class. e.g : ArrayList and LinkedList
 
 
 				   			 Set Interface(No Duplicate allowed i.e keep uniqueness) : We will maintain the uniqueness.



 # List Interface : Whenever we have to store duplicates data to store, We choose any Class from List Interface.
 	
 	 Example :i.	Store the customers names who did not place an order.(Uniqueness in name is not required names from other city could be same e.g - Aman from Delhi, Aman from Banaglore)
  
  Hence, I want to store duplicates or want to maintain the order of insertion.
  
  We will go for the List Interface implemented class i.e LinkedList or ArrayList.
  
  800 Learners want to store ---> Make a List (allow us to Duplicates names and In order insertion).
  
  
  
  Maintained The Order Means : Stored the First --> Read the First.
  
  
  ii. Stores the city name from where we got an orders
 
 
 
 
 
 # Set Interface : It is all about data Uniqueness. i.e No Duplicates Data allowed to stored in Set Interface and No Order. 
 
 
 
 
 
 
  Note : a class can implements multiple interfaces as well. Ex: LinkedList class which implements the 'List Interface', 'Dequeue Interface' and 'Queue Interface' -
 
 public class LinkedList<E> implements List<E>, Deque<E>, Cloneable{  // Here Cloneable is also an Interface.
 
 
 }
 
 
 
 
 
 */


//Example of Array DataStructure - static Data
public class Driver {

	public static void main(String[] args) {
		
		//Steps : For Each Data Structure to Store Data -
		
		//1. Store the price/data : container or box which holds integer value-
		int price[] = {500, 60, 5000, 2334, 2323, 454, 20, 8000, 323, 123}; // stored in HEAP(memory)
		
//		OR, 
		int price1[] = new int[10]; // It can hold max 10 price only --> fixed in size and during runtime we can not change
		                            // If you have 12 prices and then when we want to change --> you need to recreate
		
		
		//2. Process the price/data : find the price value above 1000 -
		for(int i = 0; i<price.length; i++) {
			
			int currentPrice = price[i]; 
			
			if(currentPrice > 1000) {
				
				System.out.println(currentPrice);

			}
		}
		
		
		
		
	}

}

//Example of ArrayList DataStructure - Dynamic Data
class ArrayListExample1{
	
	
	public static void main(String[] args) {
		
		//Creating container i.e ArrayList which will hold String Data only -
		ArrayList<String> learners = new ArrayList<String>();
		
		
		
		//Storing learners data in Array List -
		learners.add("Prakash");
		learners.add("Rohit"); // have multiple overloaded methods of 'add' method.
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
		System.out.println(learners); // [Prakash, Rohit, Prakash, Shravya, null, Shweta, null, Deva, Guatam, Shravya, null]

		// Added Ordered is maintained in ArrayList Collection or DataStructure.
		// It allowed the duplicates data. Prakash added twice.
		// We can add as many times the data in ArrayList.
		// It allowed the multiple null value in ArrayList.
	}
	
	
}
