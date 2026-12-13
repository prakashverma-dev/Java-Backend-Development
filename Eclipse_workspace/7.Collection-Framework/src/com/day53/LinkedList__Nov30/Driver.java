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
 ArrayList have inittail capacity either default caopacity or custom capacity to reserve the memory address in RAM.
 
 
 # In Array/ArrayList How an element get find in the MEMory : -
 
 arr.get(5) --> It caculates the memory address for corresponding index and directly jumps to it and get the element.
 
 Target Memory Address for Index 5 = base address + ( 4 Bytes * index) = 1000 + (4 * 5) = 1020xx memory address
 
 Note : Base adrdress alwasy given or we get after first eleemt get inserted into the Array/ArrayList.
 
 Array/ArrayList is use for READ-OPERATION i.e whenervrr an application needs more Read Operation than WRITE Operation we will use the ArrayList/Array Data structure.
 
 LinkedList is use for WRITE Operation i.e whenever an applications needs heavy WRITE Operation(INSERTION of Data and Deletion of Data) in application again and again, LinkedLISt Data structure is best choice for it to use.
 
 
 
 
 
 # Starting of LinkedList  :-
 
 LinkedList is linear data Structure 
 
 LinkedList is basically collection of connected nodes.
 
 A node is an Object having or contains some information like memory address and data itself.
 
  #LinkedList Types :- It is of three types L -
  
  i. Singly LinkedList
  ii. Doubly LinkedList
  iii. Circularly LinkedList
  
  
  # Singly LinkedList :-
  
  In Singly LinkedList, The node have two Parts -
 
 Start Part : Data Itself
 End Part : stores address of next node address/ points to next node memory address
 
 # Doubly LinkedList : -
  In Doubly LinkedList, The node have three Parts -
 
 Start Part : stores address of prev node address / points to prev node memory address
 Middle Part : Data Itself
 End Part : stores address of next node address/ points to next node memory address
 
 
 
 
 
 
In Java, LinkedList is a built-in class in the java.util package that implements a doubly-linked list data structure in Java.
 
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
 
 
 LinkedList grows size automatically, it doesnot requires or preserver any initial size or grows 50% like Arrays so for each element addition it just preserver one random space in Memory and connects to last node of LinkedList.
 
 
 In ArrayList, all elements used to seat in contiguous memory location all together in a bunch.
 In LinkedLIst, all elements can seat anywhere whereever available space in the HEAP memory; It doesn't require any Contiguous memory location for it.
 
 In LinkedList, elements are stored in the form of nodes, which are connected with each other like a chain.
 
 Each node knows/containes the memory address of next element where it stored in HEAP memory along with Data Itself, for singly linkedList.
 
 In doubly LinkledList, Each node carries threee things : prev element address, data itself, next element address


 
 It have node to operate the each element in LinkedList.
 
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


We call generally, first node in LinkedList is head and last node in linkeList is tail.
So in Singly LinkedList, if we know the address of head node only then we can traverse to all node one by one from head node to tail node with their respective address.

In Doubly LinkedList, if we know address of both head and tail, so we can travere in either direction from head node to tail node or tail node to head node, depends on which searching element is requires and close to head or tail.

Singly LinkedList : here head will point to next next node and tail will point to 'null'
Doubly LinkedList : here head will point to next next node as well as previous node i.e null and tail will point to next node i.e 'null' and point to prev node. 

Summary : -

 Ordered Data + Duplicate 
 Implementation is different than Array
 Under 'list' interface all classes have ordered and duplicates.
 
 
 
 
 
 
 # LinkedList of Two Types : -
 
 Singly LinkedList : ------one Direction----->   [Data][NextAddress] : Here Node doesnot remember previous node location.
 Doubly LinkedList :  <------Bi-Direction---->  [PrevAddress][Data][NextAddress] : Here Node remembers previous node location and next node location.
 Circular LinkedList : Circular in nature of Doubly LinkedList
 
 In Doubly LinkedList, as each node have address of previous and next element, so we can travel in both direction i.e acccess it.
 In Singly LinkedList, as each node have only address of next element, so we can travel in one direction only i.e forward side not back-wards.
 
 In Singly LinkedList, Here any node, doesnot remember the previous element memory address so we can not go backwards.
 
 						When a tail node address pointer points to 'null' --> it signifies the end of Singly LinkedList.
  
 Note: In Java, when we say linkedList, It is doubly Linked List.
 
 
 # Disadvantages of LinkedList : -
 
 As It preserve two or three data in one node, so it takes a bit memory to stores these for each new node.
 LinkedList is not suitable for READ/Search Operation of element in LinkedList, as O(N) T.C for worst case i.e if Element is at the end of the LinkedList for singly linkedList.
 
 
 
 
 # Time Complexity of LinkedList : -
 
 READING : 
 
 Random Read or Access : O(N) -->  To read or access an element in LinkedList, we need to traverse from HEAD or TAIL Node to till all elements to get desired element in LInkedList coz LikedList doesnot store continous memory location in RAM and each element address is stored to previous element.
 
  
 Suupose, These elements are stores in random space in RAM -
 
 [BLR]  [CH]   [DEL]   [HYD]   [AHM]
 
 We want to get 'HYD' so when we perform the mylinkedList.get(3) --> then it internally jumps to head or tail of the LinkedList and start checking one by one like firstly went to BLR match not found, moved to its next location ND MATCH, then next and untill HYD found it stops and return the result ---> O(N) Time Compelxity(Worst Case) for searching an element in LInkedList.
 
 Best Case Time Complexity for searching an element : O(1) when element are at HEAD NODe ot Tail Node. 
 
 
 
 
 #LinkedList Working/Doubly LinkedList  : - Java inbuilt java.util package's LinkedList class implemented the doubly LinkedList Internally for the java.
 
  
 # How It Works -
 
 LinkedList<String> city = new LinkedList<String>();   --> [null][null][null]
 
 city.add("DEL") ;   --> having address xx2334 --> [null]["DEL"][null]   
 
 In Case of LinkedList, once we insert the first element in the LinkedList, It creates the first node i.e HEAD Node i.e beginning node with its 'memory address of node' for LinkedList with updating -> assigning the added elemenmt in the 'Data Part' and next Pointer variable assigned 'null' and prev pointer variable also assigned null in case of Doubly LinkeList.
 
 						
 city.add("CH") ; --> having address xx8656  --> update the prev Node ( [null]["DEL"][xx8656] ) 
 												 current node with updated addess --> [xx2334]["CH"][null]
 
 once we insert second element --> creates the second node randmonly anwhere in the RAM SPACE available with node address, after then it updates previous node with its address --> [null]["DEL"][xx8656] 
and updates the current node with prev address and data --> [xx2334]["CH"][null]
 
 
 Similarly, Goes ON -
 
 [null][DEL][xx8656]<----->[xx2334][CH][xx9874]<---->[xx8656][PUN][xx1120]<---->[xx9874][BLR][null]
 	    xx2334                	 xx8656						 xx9874				     	 xx1120
 
 Hence, In Doubly LinkedList, HEAD Node -->  It's prev pointer points to 'null' value indicates starts of the node.
 							  TAIL Node -->  It's next pointer points to 'null' value indicates ends of the node.
 
 
 
 ##In Compare with Array/ArrayList For Searching Element/Reading  : -
 
 Since, Memory Address of LinkedList are not contiguous in nature ie random memory addresss -
 
 xx2334------->xx8656------->xx9874-------->xx1120
 
 Here, We canot predict any pattern in the memory address to build some math formula to directly reach to exact location in the memory with using index no.
 
 In Array/ArrayList : Since, Memory Addresses of Array/ArrayList are contiguous in nature -
 
  xx1000------->xx1004------->xx1008-------->xx1012
 
  Here, We can predict the pattern for the memory address to build some math formula to directly reach to exact memory location in the memory with using that index no - FORMULA :-
  
  TARGET ADDRESSS = BASE ADDRESS + (MEMORY SPACE NEED FOR THAT DATA * INDEX)
 
 NOTE : Base Address is fixed for all TARGET MEMORY Address calculation.
 
 After first insertion of element in ArrayList, we get the BASE address for that, suppose BASE ADDress = 1000.
 
 First Address = BASE Adress + (4 Bytes * 0); = 1000 + 0 = 1000
 Second Address = BASE Adress + (4 Bytes * 1); = 1000 + 4 = 1004; 
 Third Address = BASE Adress + (4 Bytes * 2); = 1000 + 8 = 1008
 Fourth Address = BASE Adress + (4 Bytes * 3); = 1000 + 12 = 1012
 


Note : For getting an element or searching an element in LinkedList, LinkedList does not use the same indexing mechanism of Array/ArrayList of calculating address through index using math formula. 


## TIME COMPLEXITY for INSERTION DATA into the LINKEDLIST : -

To Insert an Data in the middle of LinkedList : We just need to unlink the previois node and next node and update the noding connection with address new node in the Array List for new element.

Here, JUST TO ADD an element to middle for Linkedlist : 0(1) as no shifting
But, In Order to reach to that node or index where we want to insert an item/node we need to traverse to that index first then we can link or unlink new node from LinkedList- 
Hence, O(N) for traversing to that node.

OVERALL : O(1) + (N) = O(N) TC for insertion an element in between of LinkedList, though it doensot require any shifting of any elements.

 
O(1) --> for INserting or Deleting the element from first node or last node.

As For INSETION of DATA in middle, which one choose -

Array/ArrayList : O(N) coz Shifting of all elements
LinkedList : O(N) coz reaching/traversing to target node first for linking new node.

We would go for LinkedList, coz Shifting of all elements is more expensive than finding an element or searching an element from Data Structure.

# For Random Read --> Array/ArrayList
# For Random INSERTIon In Middle --> LinkedList



Note : For INSETION or DELETION of an eleement in the LinkedLIst, It doesnot require any shifting of elemmts to right or left, HEnce we use LinkedLIst for WRITE OPeration.


## TIME COMPLEXITY for DELETION DATA from the LINKEDLIST :  0(1)
 
 Takes O(1) for just insertion but before to reach that elememnt is O(N) for searchinng.  ==> Overall O(N)
 
 
 
 Note : -
 

 
 */


public class Driver {

	public static void main(String[] args) {
		
		// We declare the 'city' reference variable as a 'List Interface' with creating the object of 'LinkedList' Class which can store elements (Since LinkedList implements the List interface, this is possible ) -
		LinkedList<String> city = new LinkedList<String>(); //LinkedList doesnt require any capacity to mention as initial or custom. coz it does not store elements in contiguous memory location.
		
		System.out.println(city); // []
		System.out.println(city.size()); // 0
		
		//to store elements in city LinkedList -
		city.add("BLR");
		city.add("HYD");
		city.add("DEL"); // 2nd index
		city.add("PUN");
		
		city.add("BLR"); // can store duplicates with ordered.
		city.add("HYD");
		city.add("DEL");
		city.add("PUN");
		
		//INSERTION of an element to 2nd index/ Middle of ArrayList -
		city.add(2, "KKR");  //-->it doesnot mean it directly reaches to 2nd index like Array, Firsly it traverse through head to till this index then INSERTED a new node and updated this data into that with assigning refereence index.
		
		System.out.println(city); // [BLR, HYD, DEL, PUN, BLR, HYD, DEL, PUN]
		System.out.println(city.size()); // 8
		
		System.out.println(city.get(5));
		

 
	}

}
