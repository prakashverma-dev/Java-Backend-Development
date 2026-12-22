package com.day58.LinkedHashSet_Dec07;

import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.TreeSet;

/*
 
 
 Set :-
 
- HashSet --> Unique and Unordered(coz to get O(1) time complexity as unordered so randomly we get the the item rather dependent upon the previous and next location like In LinkedList)

- LinkedListHashSet --> Requirement : TO store unique element and maintain order of Insertion Order, we use LinkedHashSet Class 

A LinkedHashSet is backed by a LinkedHashMap Internally (which extends HashMap) to store elements. When we perform the mylinkedHashSet.add("BLR"); It calls internally put() method to insert i.e mylinkedHashSet.put("BLR", "PRESENT");

A LinkedHashSet is quite similar to HashSet but LinkedHashSet uses doubly LinkedList across all bucket index entries to remember the order of insertion of all elements.

As LinkedHashSet using Doubly LinkedList for all bucket index with one node initially, The Insertion Order in which it get inserted has maintained in LinkedHashSet.

The First Node of Each Doubly LinkedList/Entry Node holds two separate sets of links: horizontal chain vs vertical chain -

• before and after: Connects elements across different buckets index in the exact order you inserted them (called as horizontal chain : when new bucket index get added in the main row i.e each new element to maintain the insertion order).
• next: Connects elements that collided in the same bucket (called as vertical chain : when node get increases from one to two and more coz of HAsh Collison. ).


Note :  Internally, LinkedHashSet elements still places elements into buckets at random indexes based on their hash code, just like a standard HashSet works but here Doubly LinkedList used for each Bucket index to track the previous element and next element location by refering to their pointer variables.

Interally, An Element do land at random bucket index in the internal table array, and the doubly-linked list connects across those buckets.

 
LinkedHashSet is using Doubly LinkedList to maintain the order of insertion.(LinkedList + HashSet)


All Fundamental of HashSet will remain same -
> Hash Collision Concept
> Bucket Index Calculation
> Randomness stores data Remain Same coz bucket index calculation, But it will be in Order coz of Doubly LinkedList maintain it.
> Time Complexity to search an Element will remain same i.e O(1) without Hash Collision.
> Capacity Size Remain Same 16 etc.
> Treeify and Un-Treeify Features
> Re-Hashing Calculation Remain Same
> ThreeShold remain Same

>Just another Doubly linkedList instead of Singly LinkedList to remember the insertion Order.



#How LinkedHashSet Works Under the Hood : It uses two structures working together -

1. The Hash Table (Random-looking Bucket Index Placement):

	• When you add an element, Java calculates its hashCode(), applies a bit-spreading function, and determines a bucket index ((n - 1) & hash).
	• Because hash codes are distributed to avoid collisions, elements end up scattered across different bucket indices in the underlying array—not sequentially at index 0, 1, 2....interally.
	
2. The Doubly-Linked List (Insertion Order how maintained and stores data):

	• Every node stored in those buckets has two extra pointers: before and after.
	• When a new element is placed into a random bucket, its before pointer links to the previously added element, and the previous element's after pointer links to the new one.



# What Happens When You Iterate in HashSet and LinkedHashSet ?

• In a HashSet: Iteration scans the internal bucket array from index 0 to the end, returning elements in whatever seemingly random bucket order they landed in.

• In a LinkedHashSet: Iteration ignores the array index order completely. Instead, it starts at the head node (the first element inserted) and follows the after pointers one by one, giving you predictable insertion order with O(1) lookup speed.



Note : In Doubly LinkedList, three are three slots or parts mainly, when -

[prev ][data ] [next ]   --> [null] [data][next]  --> called as HEAD NODE/FIRST Node, when prev pointer address points to null. 
						  	 [prev] [data][null]  --> called as TAIL NODE/LAST Node, when next pointer address points to null.

 */

// LinkedHashSet Example -
public class Driver {

	public static void main(String[] args) {
		
		Set<String> mylinkedHashSet = new LinkedHashSet<String>(8);
		
		mylinkedHashSet.add("PUNE1");
		mylinkedHashSet.add("PUNE2");
		mylinkedHashSet.add("PUNE2"); // Duplicates Not Allowed
		mylinkedHashSet.add("PUNE3");
		mylinkedHashSet.add("PUNE4");
		mylinkedHashSet.add("PUNE5");
		mylinkedHashSet.add("PUNE6");
		mylinkedHashSet.add("PUNE7");
		mylinkedHashSet.add("PUNE8");
		
		System.out.println(mylinkedHashSet); // [PUNE1, PUNE2, PUNE3, PUNE4, PUNE5, PUNE6, PUNE7, PUNE8]
		
		// Loop Through a LinkedHashSet - Since Set Interface doesnot have .get() method so we canot get element with its actually index, though we can loop through direct element using for-each loop - 

		//Since, Set Interface doesnot have indexing, but still we want to print index (NOT ACTUAL INDEX) Though its not internal index -
		int index = 0; 
		
		for (String element : mylinkedHashSet) {
			
		    System.out.println("Item : "+ element);
		    
		    System.out.println("Index : "+ index);
		    index++;
		}

	}

}


