package com.day56.SetCollection;

import java.util.HashSet;
import java.util.Set;
/*
 
 # How HashSet Works : -
 
 
1. Created HashSet with initial capacity: 16 --> TH is 12
2. Added 12 elements -> capacity remains 16 only ( BLR7 available at index 0th )
3. Added one more element (13th element)
4. It doubled the current capacity -> 32 Capacity Now and TH is 24
5. BLR7 which was at 0th index, now moved to 16th index coz of Rehashing.

Note : -

i. Resizing of hashSet Happened during Capacity Increases : capacity increasing from 16 to 12
ii. Rehashing of hashSet happened : hash & (capacity - 1)

when capacity 16 : respective hash & (16 - 1) 
when capacity 32 : respective hash & (32 - 1) 

BLR : 123456(HashCode) & 15  --> 0th index get
BLR now : 123456(remains same) & 31 --> 16th index get now

Hence, During Rehashing BLR moved from 0th index to 16th index.

Note : When Resizing happen i.e capacity get changed, Re-hashing will happen and new calculation will get done in order to get new index and move the element to new index.
		
//Re-hashing is expensive process, so avoid re-hashing.
		// During Re-hashing  --> Re-calcualte the index position and after re-hashing index position get changed entirely.
		// To balance the overall storage and avoid co-lision --> after re-hashing.
		// Resizing : When we hit the threesold value it happened to avoid the collision.
		



 
 # Threshold is automatically calculated as -
 
  Threshold Value = capacity * loadFactor
  
  i. How To Set Custom Initial Capacity and Load Factor : Use the HashSet(int initialCapacity, float loadFactor) constructor to define the exact threshold you want before the set triggers a rehash results re-indexing and resizing -
 
 HashSet<String> set = new HashSet<>(initialCapacity, loadFactor);
 
 ii. How the Threshold Works : -
 
 Default behavior: By default, HashSet starts with a capacity of 16 and a load factor of 0.75. Once you add more than 12 elements (16 * 0.75), it doubles its internal array size and rehashes all elements.
 
 Power of two rule: Java automatically rounds your initialCapacity up to the nearest power of two (e.g., passing 20 results in an actual capacity of 32).
 
 
 
 
 
 
 
 */

class Employee{
	
	String name;
	
	Employee(String name){
		
		super();
		this.name = name;
	}
}

public class Driver {

	public static void main(String[] args) {
		
		//Default capacity 16(with 0.75 and 75% threesold with )
		Set<String> myset = new HashSet<String>();
		
		// LF(Load Factor) : Default L.F Value is 0.75 i.e 75%
		// TH (Threshold Value) : 12 (75% of 16 Value)
		
	//Note : In Case of set and HashSet, The capacity get doubled, once we hit the thresold value itself which is 0.75 of Default capcity.
		
//		Set<String> myset = new HashSet<String>(16, 1); // For LF 1 so It will get threshold as Capcity value.
		
//		Note : 0.75 LF is the best one to avoid the more collision. 
		
		myset.add("BLR1"); //6th index occupie during 16 capacity and 17th index occupie when 32 occupie.
		myset.add("BLR2");
		myset.add("BLR3");
		myset.add("BLR4");
		myset.add("BLR5");
		myset.add("BLR6");
		myset.add("BLR7");
		myset.add("BLR8");
		myset.add("BLR9");
		myset.add("BLR10");
		myset.add("BLR11");
		myset.add("BLR12");
		
		myset.add("BLR13"); //added 13th element which is above threeshold value i.e 12 (which calculate based on loadFactor i.e 0.75)

		myset.add("BLR14"); // after 13th element threeshold now 24 and capacity is 32 which is doubled the initial capacity.

		
		myset.add("BLR15"); 
		myset.add("BLR16"); 
		
		myset.add("BLR17"); 
		
		
		
		
		
		
	}

}
