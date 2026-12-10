package com.day53.LinkedList__Nov30;

import java.util.LinkedList;
import java.util.List;

/*
 
 
 #Revision of ArrayList :-
 
 
 ArrayList : -
 
 ArrayList Suitable for : Random Read or Access Data --> O(1) coz directly getting data by its index.
 ArrayList is not Suitable for : O(N) --> Insertion and Deletion in the first element or somewhere middle of Array/ArrayList.
 Here, N --> No of steps to shift left or right side elements.
  
 Insertion and Deletion in middle of List : O(N) --> So ArrayList is not preffereable for insertiona nd deletion of element coz Array or ArraLIst has to maintain the continous memory location and each time it will shitft right based on insetion and deletion.
 
 In ArrayList/Array, the item or data seating next to each other coz Array reserve continous memory location in RAM.
 ArrayList requires inittail capacity to reserve the memory address in RAM.
 
 
 
 
 
 
 # Starting of LinkedList  :-
 
 LinkedList is a built-in class in the java.util package that implements a doubly-linked list data structure.
 
 Unlike an array, which stores elements in contiguous memory locations, a LinkedList stores elements as independent objects called nodes which scattered across memory. Each node holds three things:
 
	1. The actual data
	2. A reference (pointer) to the next node
	3. A reference (pointer) to the previous node
	
Since, LinkedList implements both the List and Deque interfaces, So the LinkedList can be used as a standard list, a stack (LIFO), or a queue (FIFO).
 
 
 Similarities with ArrayList -
 
 The LinkedList class is almost identical to the ArrayList, It also stores duplicates and ordered data like ArrayList.
 
 LinkedList also can grow its size dynamically like ArrayList.
 
 LinkedList also contain same type Data, just like the ArrayList.
 
 LinkedList class has the same methods as ArrayList because both follow the List interface. This means you can add, change, remove, or clear elements in a LinkedList just like you would with an ArrayList.
 
 
 Difference from ArrayList -
 
 The major difference between ArrayList and LinkedList is that their implemention is different. As ArrayList requires or reserves the contiguous memory location to store the data but LinkedList does not require contiguous memory location to store data in HEAP MEmory, It stores data wHhereveer find the space in HEAP memory random.
 
 In ArrayList, all elements used to seat in contiguous memory location all together in a bunch.
 In LinkedLIst, all elements can seat anywhere whereever available space in the HEAP memory; It doesn't require any Contiguous memory location for it.
 
 In LinkedList, elements are stored in the form of nodes, which are connected with each other like a chain.
 
 Each node knows/containes the memory address of next element where it stored in HEAP memory along with Data Itself, for singly linkedList.
 
 In doubly LinkledList, Each node carries threee things : prev element address, data itself, next element address
 
 Java have in

 
 LinkedList doest have indexing, It have node to operate the each element in LinkedList.
 
 LinkedList : Linked means connected, List means Ordered Data + duplicates Data allowed.
 
 
 There is no concept of capacity in LinkedList. It doesnot require any initial capacity or custom capacity at all coz - LinkedList doesnot require any continous memory allocation in HEAP RAM.
 As well as LinkedList allocate elements in Dynamic Node randomly.
 
LinkedList have node concept -  a node contains or knows three things together : [Previous Element Memory Address] + [Current Element Itself] + [Next Element Memory Address]


a node --->  [ [ prev reference variable ] [Current Element] [ Next reference variable] ]

a node --->  [ [Stored Address of Previous Element ] [Current Element] [Stored Address of Next element] ]

previous reference variable : stores the memory address of next element.
next reference variable : stores the memory address of previous element.


Hence, LinkedList doesnot stores only data each time, It stores data along with previous and next element memory address for each node. In other way, we can say that Linkedlist doesnot store only data, It stores the node each time which have previous and next element memory address along with item itself.

Note : For First Element in LinkedList, the prev Address is null always and for last element in LinkedLIst, the next address is null always.



Summary : -

 Ordered Data + Duplicate 
 Implementation is different than Array
 Under 'list' interface all classes have ordered and duplicates.
 
 
 
 
 
 
 # LinkedList of Two Types : -
 
 Singly LinkedList : ------one Direction----->   [Data][NextAddress] : Here Node doesnot remember previous node location.
 Doubly LinkedList :  <------Bi-Direction---->  [PrevAddress][Data][NextAddress] : Here Node remembers previous node location and next node location.
 
 In Doubly LinkedList, as each node have address of previous and next element, so we can travel in both direction i.e acccess it.
 In Singly LinkedList, as each node have only address of next element, so we can travel in one direction only i.e forward side not back-wards.
 
 In Singly LinkedList, Here any node, doesnot remember the previous element memory address so we can not go backwards.
  
 Note: In Java, when we say linkedList, It is doubly Linked List.
 
 
 
 
 
 
 
 # Time Complexity of LinkedList : -
 
 READING : 
 
 Random Read or Access : O(N) coz Likedlist doesnot store continous memory location in RAM. It will traverse till all elements to get desired element in LInked List czo each element addrss depends upon previous and next elmenet memory addresss.
 
 O(N) --> We do not know the direct address of an elements, Need to chck all the elements to till get desired element.
 
 
 INSERTIon :-
 
 Takes O(1) for just insertion but before to reach that elememnt is O(N) for searchinng.  ==> Overall O(N)
 
 
 # Difference between ArrayList and LinkedList  -
 
 ArrayList : O(N)
 LinkedList : O(N)
 
 For Reading randomly data of list, we use 'ArrayList'. coz we know the exact memory location of element in ArrayLIst.
 For Insertion in middle of list , we use 'linkedList'.
 
 DELETION :- O(N)
 
 Delete from LinkedList
 
 Each time 
 
 */


public class Driver {

	public static void main(String[] args) {
		
		// We declare the 'city' reference variable as a 'List Interface' with creating the object of 'LinkedList' Class which can store elements (Since LinkedList implements the List interface, this is possible ) -
		List<String> city = new LinkedList<String>(); //LinkedList doesnt require any capacity to mention as initial or custom. coz it does not store elements in contiguous memory location.
		
		System.out.println(city); // []
		System.out.println(city.size()); // 0
		
		//to store elements in city LinkedList -
		city.add("BLR");
		city.add("HYD");
		city.add("DEL");
		city.add("PUN");
		
		city.add("BLR"); // can store duplicates with ordered.
		city.add("HYD");
		city.add("DEL");
		city.add("PUN");
		
		System.out.println(city); // [BLR, HYD, DEL, PUN, BLR, HYD, DEL, PUN]
		System.out.println(city.size()); // 8

 
	}

}
