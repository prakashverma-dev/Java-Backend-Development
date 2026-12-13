package com.day52.ArrayListTimeComplex__Nov26;

import java.util.ArrayList;

/*
 
 ArryList DS : -  Allow Duplicates
 				  Maintain Order
 				  Index Based : You can access or add an elements to index.
 				  Uses Contiguous Memory location to store data.
 
 Contiguous Memory Location :-
 
 Time Complexity : Time which is required 
 
 Suppose, There 20 Balls in a row with different colors stored inside a closed box, We need put hand find the 'blue' ball, So The time taking in finding the blue ball would be -
 BigO(1)   --> In first attempt Found --> Best Time Complexity
 BigO(N)  -->> In 20th attempt you found --> Worst Time Complexity. 
 
 Hence, O(1) --> your program makes one attempt to find the data.
 		O(n) --> your program takes 'n' attempt to find the data.
 
 Here, n is total number of elements or total data or total inputs.
 
 
 O(log N) Time Complexity means : With Increase at each step proble 
 
 Ex: You have 200 Records, 100 Records in left Side and 100 Records in Right Side and Similary its get in two Parts at each steps. Now, You need to find a particular record number from those 200 Records. So, -
 
  At first step  --> Either you go right side or left side (Reduced to 50% or 1/2 or half Searching Records)
  At Second step --> Again you either go left side or right side (hence, reduced to 50% records from previous)
  At Third Step --> similar ....
  
  To Calculate In how many steps, you could in gerneral find that record -
  
  Result = log200 = 8 steps takes to find the a particular record from 200 n-Records.
  Since, 2^7 = 128 and 2^8 = 256 --> We rounds off 200 to highest one i.e 256.
  
  If n = 8 --> log8 = log2^3 = 3 * log(2) = 3 * 1 = 3 steps takes to search the 8 n-records to find a element.
  If n = 32 --> log32 = 5 * log2 = 5 * 1 = 5 steps lookup the a particular element from 32 n-records.
  If n = 1024 --> log1024 = 10 * log(2) = 10 * 1 = 10 steps
  
  Note : In Computer Science, we work with base2 of log rather base10, Hence, log2 = 1
  
  
 Example1 : A Real Life Example of Logarithmic Time Complexity is : Searching a word in Dictionary (it reduces our time at each step by 50% or 1/2 in compare with previous step)
  
 Example2 : In Balanced tree, It takes log(N) time Complexity to find the element.
 
 
 # ArrayList Methods  : -
 
 
 
 
 .add(<element>) --> To add an element to end of ArrayList.
 
 .add(<index> , <element>) --> another overloaded method of add() --> Add/INSERT an element to a particular index in between or anywhere by referring the index, Here after adding, all right side elements along with that index element will get shifted to right side in order to maintain the contiguous memory allocation.
 
 
 .remove(<index>) --> Remove an element from ArrayList from that index and all elements towards right side of that index get shifted to left side.
 
 indexOf() --> 
 
 .get(<index>) --> to get an element using index unlike Array's arr[0]
 .set(<index>, <element>)() --> to set an element i.e update an existing element with index unlike Array's arr[1] = 34;
 
 .size() --> to get arrayList size.
 
 
 
 # Time Complexity of ArrayList Methods : -
 
 i. get(<index>) : Get an Element by Index : O(1) --> since, we already know the index, so it calculates the corresponding memory address with given base address and goes directly to memory address and get the element by referring the memory address.
 
 Base Address of arr1 = 5000
 Base Address of arr2 = 10,000 
 
 arr1.get(246) --> 5000 + (4 Bytes * 246) = 
 
 For primitive data = 4 bytes size of memory space
 For non-primitive data = 8 bytes size of memory space for reference variable.
 
 **Real-life Example : Every books or Notes have indexing numbers in the first page of Book, which highlights the chapter or sub-topics in order to reach that chapter or sub-topic in one go rather searching or looking for that topic or chapter entire book.
 
 Note : We can say that if we doing random read from Array/ArrayList by index, the time complexity would be O(1).
 
 
 
 
 ii. Adding Or Insertion of element in ArrayList : -
 

 add(<index>, <element_get_added_in_middle or first> ) --> O(n)  -->  When adding element in the first or somewhere in the middle.
 Here, n is no of elements moved to right side.
 
 add( <element_get_added_in_last> ) --> O(1) --> adding an element to end of ArrayList.
  

 
 
 iii. Removing an Element from ArrayList : -
 
 remove(<last_index>) --> O(1)  : Removing an element from end of an Array/ArrayList
 remove(<middle_index or first_index>) --> O(n) : Removing an element from first or middle of ArrayList.
 
 Note : -
 
 When to use Array/ArrayList --> Requirement for random read an element from Data Structure or Array/ArrayList.
 
 When Not to use Array/ArrayList : For Inserting Element in first or in between the ArrayList. Coz just to insert one element in between we need to shift all elements like whatever present in the right side to one step next which takes more operation than adding one element in between.
 
 For Removing element from first or in between the ArrayList coz it also takes shifting of all right elements to one step before, which takes more of shifting operation than removing single item from it.
 
 
  
  
 iv. Updating an exiting element from ArrayList :- O(1)
 
 set(<index>, <element>) : O(1) --> Since, we reaching element directly with its index and removing and updating in place with no-shifting required right size which done in single step and also no resizing of ArrayList happened it remained same before updating and after updating.
 
 
  Q. What is difference between Array and ArrayList ?
 
 Array is always in fixed size, once we define we canot change its size at run-time or dynamic.The Reason Array is static in nature.
 Array is fast in compare with ArrayList.
 Array can stores both primitives and Objects data in it.
 Array does not support generics to define the type explicitly.
 Array use arr.length property to get the size or length.
 
 
 ArrayList is resizable in size i.e automactically grows its size as per elements at run-time and suitable for Insertion or Deletion Operation operation easily in ArrayList than Array. The reasin Array is dyanmic in nature. 
  ArrayList only stores non-primitive data i.e only stores Object. So In order to store primitive data we require the wrapper class like Integer or Boolean to store these primitive data in ArrayList Data Structure.
 ArrayList support or uses generics to define the type of Data we are using for compile time 'Type-Safety-Check'.
 Array use arr.size() method to get the size or length.
 
 
 
 */
public class Driver {

	public static void main(String[] args) {
		
//		For Array of 10 Size -
//		Note : Resizing of Array once is defined is not possible, we can update it but we can not remove the element, we can set to its default value like 0 or null but Array length would be same.
		
		int[] arr = new int[10];
		
		System.out.println(arr);
		System.out.println(arr.length);
		
		arr[0] = 1;
		arr[1] = 2;
		arr[2] = 3;
		arr[3] = 4;
		arr[4] = 5;
		arr[5] = 6;
		
		arr[2] = 0;
		
		System.out.println(arr.length);

		
		
//	For ArrayList -
		System.out.println("------ArrayList----------");
		ArrayList<String> cities = new ArrayList<String>(12);
		
		System.out.println(cities); // []
		System.out.println(cities.size()); // 0
		
		//i. adding an element -
		cities.add("BLR");
		cities.add("DEL"); // adding a element here
		cities.add("PUN");
		cities.add("CHD"); // deleting this item i.e 3rd index
		cities.add("KOL");
		cities.add("DUU");
		cities.add("PK");
		
		System.out.println(cities); // [BLR, DEL, PUN, CHD, KOL, DUU, PK] 
		System.out.println(cities.size()); // 7
		
		// ii. adding an element to random particular index : all elements along with that index and all right side elements get shift to right side.
		
		
		cities.add(1, "HIM");
		
		// iii. Removing 3rd Index : After removing 3rd index : All right side elements of 3rd index get shifted to left one by one and last index get 'null' value from total size i.e 8 and also Array length get reduced from 8 to 7 in real-time.
		cities.remove(3); 
		
		System.out.println(cities); // [BLR, HIM, DEL, CHD, KOL, DUU, PK]
		System.out.println(cities.size()); // 7
		
		
	   // iv. To get an eleemnt using index -
		String city = cities.get(0);
		System.out.println(city); // BLR
		
		//v. To update an existing element using index -
		System.out.println(cities);
		cities.set(1, "Rajasthan");
		
		System.out.println(cities);

	}

}
