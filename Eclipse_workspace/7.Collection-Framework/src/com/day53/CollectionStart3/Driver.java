package com.day53.CollectionStart3;

import java.util.LinkedList;

/*
 
 
 
 
 ArrayList : -
 
 Insertion and Deletion in middle of List : O(N) --> So ArrayList is not preffereable for insertiona nd deletion of element coz Arry or ArraLIst has to maintain the continous memory location and each time it will shitf left based on insetion and deletion.
 
 In ArrayList, the item or data seating next to each other coz Array reserve continous memory location in RAM.
 ArrayList need inittail capacity to reserve the memory address in RAM.
 
 
 LinkedList :
 
 LinkedLit doesnot reserve continous memory location. WHereveer it will find the space in RAm, it will get stored randomly places. The Reason -
 LinkedList Each element knows the address or memory location of next element.
  ArrayList doesnot need inittil capacity coz we do not reserve any continous memory address in RAM wheree as it can occupie any random space availabe in memory with next location address.
 LinkedList doest have indexing, It have node to operate the each element in LinkedList.

LinkedList have node concept -  node contains three things at a time : Previous Item Address + Data or Item + Next Item Address
node --->  [ [Stored Address of Previous Element ][Data][Stored Address of Next element] ]

Hence, LinkedList doesnot stores only data each time, It stores data along with previous and next element memory address for each node. In other way, we can say that Linkedlist doesnot store data, It stores the node each time which have previous and next element memory address along with item itself.

Note : For First Element in LinkedList, the prev Address is null and for last element in LinkedLIst, the next address is null always.

 Ordered Data + Duplicate 
 Implementation is different than Array
 Under 'list' interface all classes have ordered and duplicates.
 
 
 # LinkedList of two Types : -
 
 Singly LinkedList : ------one Direction----->   [Data][NextAddress] : Here Node doesnot remember previous node location.
 Doubly LinkedList :  <------Bi-Direction---->  [Data][NextAddress] : Here Node remembers previous node location and next node location.
 
 
 In Java, when we say linkedList, IT is doubly Linked List.
 
 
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
 
 
 
 */
public class Driver {

	public static void main(String[] args) {
		
		//Creating object of LinkedList which can store elements -
		LinkedList<String> city = new LinkedList<String>(); //doesnt need to define the capacity initially in LinkedList. coz it does not store elements in continous memory location.
		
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

 
	}

}
