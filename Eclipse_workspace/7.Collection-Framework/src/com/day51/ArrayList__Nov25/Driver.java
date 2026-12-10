package com.day51.ArrayList__Nov25;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/*
 * 
 * 

  # List Interface : - It have some extra public abstract methods than Parent 'Collection Interface''s public abstract methods -
 
 
 .get() --> abstract method used to get the element of provided index of List Items i.e ArrayList Items or LinkedList Items.
 .indexOf() method --> abstract method to get the index of provided arrayList element.
 
 
 List Interface supports index based accessing or operation.
 
 
 
 
 
  # ArrayList DataStructure or Class : -
  
  
  An ArrayList is like a resizable array.
  
  It allows Duplicates, Ordered Items.
  
  ArrayList internal functional behaves same way, only it is resizable in nature.

  ArrayList is part of the java.util package and implements the List interface.
  ArrayList is Dynamic in nature unlike Array is Static in nature.
  ArrayList overcomes the limiatation of Array i.e fixed in size(We can not change the size of an array once it is declared).

 Note : The difference between a built-in array and an ArrayList in Java, is that the size of an array cannot be modified (if you want to add or remove elements to/from an array, you have to create a new one). While elements can be added and removed from an ArrayList whenever you want.
 
 Ex:- For Array -
  int products[] = new int[10]; // it can hold max 10 products only. If you have 12 products then neeed to re-declare with its size.
 

 ArrayList is Dynamic Array means Array size will automatically grows by 50% when current capacity get fulled.  
 Do not need to worry about the size or capacity of ArrayList, It automatically get doubled when size gets full)
 Command line Arguments Array is Dynamic Array.

 
 
 
 
 
 # How to Create an ArrayList :-  
 
 To use an ArrayList, you must first import it from java.util:

Syntax :  List<E> cars = new ArrayList<E>(); // used Parent List Interface
		  ArrayList<E> cars = new ArrayList<E>(); // used ArrayList Interface
		  

E --> To declare the 'Type' of the ArrayList Data to get stored. Ex:
ArrayList<String>  --> ArrayList to store String Data only.
ArrayList<Integer>  --> ArrayList to store Integer Data only.



Here, we can use methods like add(), get(), set(), and remove() to manage your list of elements.



 //  Person<String> p = new Person();  // For Custom Class Type of Person is String Specifying.
// Person p = new Person();


 
 
 
 
  # What is generic in Collection Framework ?
 
 Generic in collection Framework is way to define the 'Type' of Collection's Classes that which data they getting to hold by user like Array we used to defined String or int -
 
 'generic' defined by angular brackets with its Types inside.
 
 String names[] = new String[3];// Array gonna store String Type Data only.
 
 ArrayList<E> myArryList = new ArrayList<E>; 
 
 E --> E is Type of ArrayList which data we gonna store. Hence, It stores one type of Data only.
 
 ArrayList<String> myArryList = new ArrayList<String>(); // ArrayList gonna store String Type Data only.
 
 
 Note : generic used in collection Framework's classes to maintained the 'Type Safety' of Data Structure's passed Data like to store -
 
 for 'Integer' type  -->  only integer data can be added later; 
 
 for 'String' Type --> only string data can be added later.
 
 
 
 
 
 # ArrayList Default Capacity  : -
 
 Once we just define the ArrayList, The capacity is zero.
 
 List<Integer> nums = new ArrayList<Integer>();
		
 System.out.println(nums.size()); //0
		
 Once we just added one element in the ArrayList, The default capacity gets 10 i.e inialize the ArrayList with 10 capacity.
 
 Hence, till 10 elements ArrayList will not grow, Once we exceeds the 10 capacity i.e we added 11th element, ArrayList Grows 50% of previous mentioned Capacity of ArrayList.
 
 if Default capacity 10 --> grows  50% i.e 15 capacity i.e new capacity.
 if 20 manual capacity --> grows 50% i.e 30 capacity i.e new capacity.
 
 Note : Once we create an empty array with adding one element, system create default 10 size Array or ArrayList capacity.
 
 Note : Once current capacity is full, ArrayList will go through re-sizing of capacity to update the new capacity by 50% increase. 
 
 Interview Questions : Once current capacity is full. we added 10 elements. If you are adding 11th element,
array list will go through re-sizing and capacity will be increased by 50%. In this case new
capacity will be 15.


 
 # We can resize the Default Capacity of ArrayList Manually : -
 
 When we know beforehand the no of initial Capcity of ArrayList, we can explicity create the capcity of ArrayList by that numner.
 
Ex: In an application, when we know initial products would be 100 we define the ArrayList with 100 capacity.

We avoid re-sizing of ArrayList again and again, the reason we define with initial capcity. coz Re-sizing is expensive in nature.

 Syntax -
 ArrayList<String> myArryList = new ArrayList<String>(<mention_capacity);
  
 
 

# How does Array or ArrayList Works Internally/Contiguous Memory Location :-

 When we create Array or ArrayList it occupies memory in HEAP.
 
 Rule1 : Array or, ArrayList use contiguous memory location to store the all data together means items seats to next each Other without breaking the contiguous memory location.
 
 It fits in block of contiguous memory location in slot.
 
 Array or ArrayList never uses non-contiguous memeory location to seat.
 
 If Adding even one element in Array/ArrayList, if contiguous memory location is not there it will changes it entire position to find empty space where all together seat each other.
 
 Suppose, ArrayList have 10 element(0 to 9th index) and you removed 5th index element --> now 5th index is empty now..so next index all item get shifted one by one to left in order to satify the contigous memeory location seating arrangement. --> Now after shifting all 9th index will get empty ---> hence element ocupied from 0th to 8th index now (9 elememnt)
 
 If Adding element in between the Array/ArrayList ---> All elements will get shifted one step right side after that elememnt to satisfy the contiguous memory location seating arrangement.
 
 
 Rule2 : Array/ArrayList indexing always start from 0. It easy to calcualte memory location -
 
 We can read array element by index using List Interface .get() method -
 
 		//To get the element via index -
		System.out.println(city.get(0)); // Kolkata
		
# How memory address get calcualted : -

base_Addresss = 1000 (suppose)
Each Integer takes = 4 Bytes Memory Space To Reserver IN HEAP memory.

Next_Address = bases_addresss + (memory_ocupie_size * index) 

For 1st Element, Address -
Address = 1000 + (4 Bytes * 0) = 1000

For 2nd Element, Address -
Address = 1000 + (4 Bytes * 1) = 1004

Suppose, I want to go to 5th Element -
Address = 1000 + (4 Bytes * 4) = 1016  --> Directly goes to 5th location.


1000 --> 10004 -->  1008  --> 1012  --> 1016(5th element)
 
 
 Q. Suppose, There are 200 elements in an Array(continous memory location) and 1000 is the base Addresss. Find the element of 50th Index from this Array ?
 
  
we perform - 

mylist.get(50) --> It will not fetch the element from one by one from first index till next index. It directly calculates the memory address coressponding to this index and reaches there in memory slot to fetch the value and display it. Hence, The reason Array/ArrayList have O(1) time complexity in reading data.
 
 50th Index element Memory Address = base_address + (memory_occupie_size * index of elemet)
 
 							  = 1000 + (4 Bytes * 50 th)
 							  = 1000 + 200
 							  = 1200  --> It is Memory Address of 50th index element.

 
 
 
 
 
 # Note : For reading item or accessing item, Array or ArrayList is best coz It takes O(1) Time complexity coz we knw the index before hand to reach to that element when we want to access any element by its index.
 
 Array/ArrayList is not suitable for deletion of Item and Insertion of Item in between coz Array has to shift left or rigth each time while these operation to maintain the contiguous memory location.
 
 
 
 Note : If there is not enough contiguous memory available in the heap or RAM when allocating an array (or when an ArrayList needs to resize its underlying array), the allocation fails and throws an out-of-memory error or returns a null pointer, even if the total free memory scattered across the system is larger than what you requested.
 			   
 
 */


//ArrayList Example with Integer Data -
class Driver1{
	
	public static void main(String[] args) {
		
//		#1. To store Integer numbers, we need to use Class 'Integer' as its type, as Collection doesnot work with primitive types, It works with Object type -
		Collection<Integer> nums = new ArrayList<Integer>();

		
//		Note : Collection Framework all classes works with Objects not the primitive values. The Reason we added the Collection<Integer> Not, Collection<int> as In generic we defines its Type inside the angular brackets.
		
		nums.add(5);
		nums.add(6);
		nums.add(10);
		nums.add(7);
//		nums.add("18"); //coz of generic in Collection Framework, we get the compile-time Error.
		
		System.out.println(nums); // [5, 6, 10, 7]
		
//		#2. Ways to Print Each item directly from the Array without using their index -
		
		
		
		//i. for-Each Loop : We can read the each items added in the nums object or ArrayList using forEach loop -
		for(Integer myNum : nums ) { // OR, int myNum  --> as here myNum we just defines the myNum.
			
			System.out.println(myNum); // Each Items
		}
		
		
		//ii. forEach() method : We can also use the .forEach() method (introduced in Java 8) with a lambda expression or method reference -
		nums.forEach(item -> System.out.println(item)); // // Single-line lambda Expression
		
		// Multi-line lambda Expression when we have more than one statement or logics -
		//we use curly braces to wrap the multiple statement together -
		nums.forEach(item -> {
			
			if(item >= 7) {
				System.out.println(item); // filter out only nums which is greater than 7 or equal.
			}
		});
		
		//iii. Using .forEach() with a Method Reference : If you are simply passing each element directly into a single method (like printing), you can make the code even cleaner using symbol :: -
		nums.forEach(System.out::println);
		
		
		
//		#3. To get the indexing based ArrayList, Must Declare ArrayList with Either 'List' Type or, 'ArrayList' Type to get access of .get() method -
		
		List<Integer> nums1 = new ArrayList<Integer>();
		
		nums1.add(10);
		nums1.add(7);
		nums1.add(9);
		nums1.add(15);
		
		System.out.println(nums1); // [10, 7, 9, 15]
		
		//To get the element corresponding to index -
		
//		System.out.println(nums1[0]);  XX
		System.out.println(nums1.get(0)); // 10
		System.out.println(nums1.get(3)); // 15
		
		
		//To print the index -
		System.out.println(nums1.indexOf(9)); // 2
		
		
		

	}
}

//ArrayList with Default Capacity and Resizable the Capacity : -
class Driver2{
	
	public static void main(String[] args) {
		
//		#1. The capacity of ArrayList, when we just defined it : 0
		
		List<Integer> nums = new ArrayList<Integer>();
		
		System.out.println(nums.size()); //0
		
//		#2. Once we added only one element in ArrayList, Default Capcity of ArrayList Get : 10 -
		
		List<Integer> nums1 = new ArrayList<Integer>(); 
		
		nums1.add(1); // Now Capacity get 10 --> 0 - 9th Index
		nums1.add(2);
		nums1.add(3);
		nums1.add(4);
		nums1.add(5);
		nums1.add(6);
		nums1.add(7);
		nums1.add(8);
		nums1.add(9);
		nums1.add(10);
		
		nums1.add(11); // Now Capacity get updated after crossing 10th element --> 15 new capacity ( 50% of 10 = 15 ) --> 0 - 14th Index
		
		System.out.println(nums1.size()); //11
		
		//Let's try to cross 15 element -
		nums1.add(12);
		nums1.add(13);
		nums1.add(14);
		nums1.add(15);
		
		nums1.add(16); // Now Capacity get updated after crossing 15th element --> 22 new capacity ( 50% of 15 = 22 )  --> 0 - 21th Index

//		#3.  We can set the initial capcity of ArrayList : till this Array will not grow -
		
		List<Integer> nums2 = new ArrayList<Integer>(50); // ArrayList will not grow untill reaches 50. (index --> 0th to 49th index)
		
		nums2.add(34);
		nums2.add(12);
		
		System.out.println(nums2); // [34, 12]

	}
}





// ArrayList Example with String Data -
public class Driver {

	public static void main(String[] args) {
		
		//Default capacity of ArrayList when we dont assign any value to ArrayList Constructor : 10 size(0th - 9th Index byDefault)
		ArrayList<String> city = new ArrayList<String>(); //This will grow dynamically.
			
		System.out.println(city.size());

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
		
		System.out.println(city);
		
		//To get the element via index -
		System.out.println(city.get(0)); // Kolkata



	}

}



