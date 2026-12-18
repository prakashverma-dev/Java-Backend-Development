package com.day55.HashSet_InternalDec02;

import java.util.HashSet;
import java.util.Set;

/*
 
 # HashSet : unique elements + un-ordered elements + one null allowed.
 
  HashSet doesnot have their own implementation so it uses HashMap internally all time, It stores key-value pair - key as element of hashSet and value as dummy 'PRESENT' Object.

 HashSet is backed by HashMap Internally and works with hashtable where elements stores in the array of buckets with  key-value pair, default storing bucket index are 0th to 15th index as 16 capacity default.
 

 In HashSet. once the new element hit to the Threesold numbers then it just increase to double from previous capacity.
 
 By Default 16 cpacity(12 TH) --> Increase 32 Capacity(24 TH) (16 * 2 = 32 --> 32*2 = 64 --> 64*2 = 128 )
 
 
 
 
 
# Internal Working of add() method in HashSet/HashMap during an element insertion :-

 
  	Set<String> set = new HashSet<String>(7); //size 7(0th 6th) 
		
  	set.add("BLR");
  
  It goes through multiple steps to store that elemet to a particular random index in HASH TABLE -
  
  Steps :-
  
  1. We are adding the first element "BLR" - set.add("BLR") -> It will calculate the hashCode for the element "BLR" -
  
  	 "BLR".hashCode(); --> 245638
  	 
  2. Identify the bucket index using bitwise AND Operator over hashCode -
  
  
	  desiredIndex = hash & (cap - 1) 
	  			   = 245638 & 6 
	  			   = gives no between 0th to 6th = 3rd index(suppose)
	  			   
	  Note : Here, we can replace 'hash' with 'spreadHash' in order to avoid Hash Collision and better result. 
  	
  3. Once the bucket index get identified, It will not just store the value to that index, It creates a Singly LinkedList with one node to that bucket index and stores that element to created node i.e at 'head node' in key section and it doensot store any value to its value section, so it stores the 'PRESENT' dummy value as well as it stores the hashcode to its hash section.
  
  4. In Pointer Variable, it stores the 'null' if there is no collision happened at that bucket index, otherwise it stores the next node addresss.
  
  5. Next Element, suppose, adding 'Chennai' --> Repeat step 1 to 4 and suppose we get 2nd bucket index where it get stored.
  
  Note : For Each bucket index, there will be initially same No of Singly LinkedList creates with one node i.e Head Node.
  
  6. Adding 3rd element : set.add("Delhi") --> hashcode : 245638 (suppose, JVM gives Same hashcode as BLR) 
  
  	"Delhi".hashCode(); --> 245638  --> will tend to take again 3rd index
  	
  
  7. Now, it will try to store "Delhi" at 3rd index
  8. It will check, is there any element already stored at the 3rd index or not ?
  9. If not element at 3rd index --> it will add the element (Delhi) as newly element to that index.
 10. If any element is already occupied that 3rd index there : Then there will be two condition -
 11. First Condition - element might be duplicate, How it will identify ? --> by calling equals() method, if it return true means duplicates and then it will skip the element. 
 
 "<Existing>".equals("<newElement>") --> "Delhi".equals("Delhi") --> true
 
 12. Second Condition - "BLR".equals("Delhi") --> false, This means "Delhi" is new element to that index and This situation is called as hash collision and now it will store both of the elements at same bucket index/3rd index. and "Delhi" get stores to next node in the singly LinkedList to that bucket index i.e 3rd index.
  
  Hence, if Singly LinkedList have only one node means There is not hash Collision and stores one element per index in singly LinkedList. and Hash Collion occured atleast once, we may see multiple nodes to that bucket index.
  
  Hash Collision : Means for two different Object we recived the same hasCode and index calculation also produced the same index and this situation called as Hash Collision.
  
  Note : For same index, hashCode for all elements stored in the Singly LinkedList will be same.
  		 For same hashCode for multiple elements get stored to same index or index wll be same.
  		 
  Note : Same HashCode === Same Index No Given.
  
  equals() method will only call when there is node created with element.
  
  Note : For two different objects, JVM may return same hashcode for these two different objects(Limitation of JVM). Ideally, it should return two different hashCode for two different Object. 
  
  Note : For two Objects, If it returns same hashCode for same object then it is duplicates elements.
  
  Note : Whenever hash Collision comes it adds a new node to the Singly LinkedList. 
  
  
  Note : Same no of Singly LinkedList always get created with one node for new element addition for that index.
  
  
  
  
  
  
 
 Note : Here In HashSet/HashMap, In Data Part(called as Payload) in Singly LinkedList, we store three values : key and value for each element as well as hashcode as 3rd value for that element. Here, In HashSet, key refer to the actual data and 'value' refer to the 'dummy PRESENT object' AND, In Address Part(Pointer), stores next node addrssss.
 
Note : In Singly or Doubly LinkedList, Data part called as Payload and Address Parts called as Pointers.

Note : In HashMap and HashSet, each singly LinkedList Node contains two parts : -

Part One : It consists of three fields - 
 			a) key : the actual data i.e element
 			b) value : dummy PRESENT object for HashSet and actual key's value for HashMap
 			c) hash : hashCode of the key field
 
Second Part : It stores next reference variable, Points to the next node when collisions occurs or stores 'null' when there is no collision for bucket index.

	[key][value][hash][next]
 
 
   






Note : In HashMap and HashSet, each bucket index stores a singly LinkedList

HashSet doesnot have .get() method. coz we only store the key no value. Instead it provides .contains() method to check is current elemt is part of set or not.   myset.contains("BLR")  --> true or false

Note : Suupose a index have more no of collision and "BLR" at the last node of Singly LinkedList then -

myset.contains("BLR") --> calculated tht collision index --> search the "BLR" to that bucket index linearly --> O(N) time complexity. 

Note : At HashCollison there is O(N) time complexity in worst case for searching.

This singly LinkedList automatically get converted into the balanced binary Search Tree(Red-Black Tree), when the hash-Collision happen more than 8-times at that bucket index or singly bucket.
 
 */
public class Driver {

	public static void main(String[] args) {
		
		Set<String> myset = new HashSet<String>(7); // 8 Taken --> TH : 6
		
		myset.add("BLR");
		myset.add("Delhi");
		
//		myset.get() ; There is not get() method in HashSet.
		Boolean isExist = myset.contains("BLR"); // always returns 'Boolean' Type.
		System.out.println(isExist);

	}

}
