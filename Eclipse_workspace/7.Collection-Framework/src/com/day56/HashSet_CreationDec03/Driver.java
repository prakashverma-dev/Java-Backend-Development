package com.day56.HashSet_CreationDec03;

import java.util.HashSet;
import java.util.Set;
/*
 
 
 # In Set or HashSet : The Initial Capacity is 16 and its Threeshold value is 12 which is calculated 75% of Capacity.
 
  When the Insertins Elements hit the Threeshold in HashSet, it get doubled of previous size i.e previous 16 size then 32 new size get allocated unliked in ArrayList get just 50% from previous size and especially when capcity get fulled then only.
  
  Note : In Set or HashSet, always Capacity is multiple of previous capacity for next capacity or upper side to mentioned capacity.
  
  For 16 Capacity --> 32 Capacity new size
  For 50 Capacity --> 64 Capacity new size(As 16 - 32 - 64 - 128 - 256 - so on.)
  
  
  
 # How to create HashSet with Default values : -
 
 import java.util.HashSet; // Import the HashSet class from java.util package

	Set<String> cars = new HashSet<String>();
	
	OR,
	
	HashSet<String> cars = new HashSet<String>();

Since, 'HashSet' Class is implemented from the Parent 'Set Interface', we can create the Object of HashSet Class using 'Set Instance as well'.

Now you can use methods like add(), contains(), and remove() to manage your collection of unique elements.




 
 
 # Concept of Load Factor and Threshold :  
 
 Syntax : 
 
 Set<String> myset = new HashSet<String>( <initialCapacity> , <loadFactor>);
 
 Here, Load Factor(LF) : It is bydefault as 0.75 value means 75% of Capacity. Load Factor is a value which is used to calculate the ThreeShold value for the current HashSet.  Hence, ThreeShold will be = 75% * 16 = 12
 		Load Factor is 0.75 to serve the better available space for hashSet and avoid the hash Collision.
	
		  

  		Initial Capacity : The default capacity is 16 for HashSet or Set unless we didnt add our custom capacity. 
 	
 		Threshold(TH) : It get calculated based on Load Factor, default 0.75 LF.
 		 				TH = LF * Capacity = 0.75 * 16 = 12 
 					    To Optimize the space efficiently for hashSet we keep 75% as Threesold.
 					    
 					    
 Note : In Set or HashSet, The capacity get doubled with previous capacity, once it hit the thresold value.
 
 	
 i.) To create hashSet with Default values -
 
 
 Set<String> myset = new HashSet<String>(); // Default Capacity : 16 & ThreeShold : 12 (75% of Capacity)
 
 Means - 
 
 Set<String> myset = new HashSet<String>( 16 , 0.75);

		
 ii.) To create hashSet with Custom values -

Set<String> myset = new HashSet<String>(16, 1); // For LF 1 so It will get threshold as Capcity value.
  
Note : 0.75 LF is the best one to avoid the more collision. 

 
 Set<String> myset = new HashSet<String>(32); // MEans LF = 0.75 bydefault and Capcity is 32.
  
  
  
  
  
  
  
 #Concept of Resizing and ReHashing of HashSet : -
 
 
 Resizing : It means when the HashSet capacity get doubled from initial Defined capacity or previous capacity.It also occures to avoid the collision.
 ReHashing(ReIndexing) : As capacity get changed, hence as result re-hashig will be happen and we will get new desire index.
 			 			 It happened to balance the overall storage to get store element and avoid collison as before available 0-15th index now 0th -31th index so new location get.
 
 A(hashCode) + C(capacity) = C(desire_index)  --> here capacity get changed hence, desire index will be change as well.
  
  
  Set<String> myset = new HashSet<String>(); // 16 Capacity; 12 Threshold

1. Created HashSet with initial capacity: 16 and TH is 12
2. Added first element myset.add("BLR1") -->  BLR1 get at 6th index
3. Till Added 12 elements -> capacity remains 16 only
4. Added one more element (13th element) --> capacity gets doubled the current capacity i.e 32 Capacity Now & TH is 24
5. BLR1 which was at 6th index, now moved to 22nd index coz of Rehashing.

The movement of Index shiting happened coz of Resizing of Hashset results we need to calculate the desire index called Re-Hashing.

i. Resizing of hashSet Happened during Capacity Increases : capacity increasing from 16 to 32
ii. Rehashing of hashSet happened : hash & (capacity - 1) 
									243434 & 15 (Previous when 16 Cap)  = 6 index get
									243434 & 31 (New when 32 Cap) = 22 index get

Note : During Resizing, again Rehashing calculation will be done and we get new index. Hence, "BLR1" moved from 6th index to 22nd index.

Note : Re-hashing is expensive process, so avoid re-hashing. Coz during this it need to move the all elements from one index to another. Suupose for 10k products all elements getting moved.


Note : WHen There is 10k products to store, we define the HashSet with 10k initial Capacity not the default 16 to avoid the rehashing again and again., if we assign with 16 or bymistake then Rehashing will happen again and again after each resizing internal and which is expensive. 

In real-time there's rehashing happen once.

We can call Re-hashing as Re-indexing calculation for all the elements coz of Resizing.









 
 # Threshold is automatically calculated as -
 
  Threshold Value = capacity * loadFactor
  
  
  Note : Default capacity starts from 2^4 i.e 16 and increase the capacity as per mentioned custom capacity in the nearest next power of 2^5=32 and 2^6=64 and 2^7=128 so one.
  
   Power of two rule: Java automatically rounds your initialCapacity up to the nearest power of two (e.g., passing 20 results in an actual capacity of 32 which is next power of 2 from previous capacity ie 2^5 = 32).
     
  
  i. How To Set Custom Initial Capacity and Load Factor : Use the HashSet(int initialCapacity, float loadFactor) constructor to define the exact threshold you want before the set triggers a rehash results re-indexing and resizing -
 
 HashSet<String> set = new HashSet<>(initialCapacity, loadFactor);
 
 ii. How the Threshold Works : -
 
 Default behavior: By default, HashSet starts with a capacity of 16 and a load factor of 0.75. Once you add more than 12 elements (16 * 0.75), it doubles its internal array size and rehashes all elements.
 

 
 
 
 */




public class Driver {

	public static void main(String[] args) {
		
		//Default capacity 16 and Threshold 12 (75% of Capacity)
		Set<String> myset = new HashSet<String>(); // In Case of set and HashSet, The capacity get doubled, once we hit the thresold value.
		
		// LF(Load Factor) : Default L.F Value is 0.75 i.e 75%
		// TH (Threshold Value) : 12 (75% of Cap)
		
		
		myset.add("BLR1"); //6th index occupie during 16 capacity and 22nd index occupie when 32 occupie.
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
		
		myset.add("BLR13"); //added 13th element which is above threeshold value i.e 12

		myset.add("BLR14"); // after 13th element, capacity get doubled i.e 32 new capacity and now threeshold is 24.
		
		
		myset.add("BLR15"); 
		myset.add(null);
		myset.add("BLR16"); 
		
		myset.add("BLR17"); 
		 
		System.out.println(myset);
		
		// Making Load Fact : 1 --> Means Thresold value will be same as Capacity hence for 16 capacity , 16 will be thresold..so When hashSet hit its full capacity then its get doubled. Which is not recomended by HashSet. Best PRactice to keep it as 0.75 to avoid more collision.
		
		Set<String> myset1 = new HashSet<String>(16, 1); // For LF 1 so It will get threshold as Capacity value.
		
//		Note : 0.75 LF is the best one to avoid the more collision. 
		
		
		
	}

}
