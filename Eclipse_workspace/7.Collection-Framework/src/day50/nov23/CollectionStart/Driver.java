package day50.nov23.CollectionStart;

import java.util.AbstractSequentialList;
import java.util.ArrayList;
import java.util.Deque;
import java.util.List;

/*
 * 
 
 
 
 
 
 
 
 
 
 
 We used to store data in 'Array' which was Static Array.
 
 
 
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
 when we know size of the data or, size of input beforehand. We will use array 
 Array Provides the limited functionality i.e less methods to perform over data i.e add, delete, read.
 
 
 Array Limitation : -
 
 Array is fixed in size and static in nature --> size gets decided at the time of compilation and we can not add more elements once array is defined.
 int products[] = new int[100]; // it can hold max 100 products only
 
 If you want to add 200 products ---> You need to recreate or re-define again.
 
 
 You can not add items in run-time in Array once array is defined.
 
 If data size is matters i.e get varies/changed --> Array is not right data type.
 Array is static in nature by default.
 
 
 # Collection Framework : To overcome the Array limitation and limited Functionalities, Java come up with Collection Framework. It allow developer to store and process the data smoothly with more methods inbuilts to process the data .
 
 Framework : Common functionalities will be present and serving needs for all java application or most of the developers needs. e.g : .add() etc.
 
 From Java 1.2 they re-designed all collection related classes. They re-oganised it and given name as 'Collection Framework'.
 
 
 
 #Collection Framework Hirachechy : -
 
 Collection is a top or root Interface.Under that we have two more sub-Intefaces which extends from Parent 'Collection' Interface with more functionality in it i.e List Interface and Set Interface.
 
 There is another Interface i.e 'Map Interface' which is not extends from 'Collection Interface'.
 
 List Interface
 Set Interface
 Map Interface
 
 
 
 Note : a class can implements multiple interfaces as well. Ex: LinkedList class which implements the 'List Interface', 'Dequeue Interface' and 'Queue Interface' -
 
 public class LinkedList<E> implements List<E>, Deque<E>, Cloneable{  // Here Cloneable is also an Interface.
 
 
 }
 
 
 # List Interface : - List  Allow to stores Duplicates data and Ordered Data i.e Insertion and read will be Ordered.
 			It can allow multiple nulls data.
 			
 There are two Classes implements from List Interface to supports List Interface -
 
	 a) ArrayList : Flexible in size 
	 b) LinkedList
 
 
 #a) Array List Syntax -
 
 Duplicates
 Ordered
 Allow Multiple Duplicates
 
 ArrayList<String> learners = new ArrayList<String>();
// Person p = new Person();
// Person<String> p = new Person();  // Type of Person is String Specifying.

 ArrayList<E>  --> E (type of data eg: String, int)
 
 ArrayList<String>  --> Array List to store the String Object only. 
 
 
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
