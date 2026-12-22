package com.day54.SetInterface_Dec01;

import java.util.HashSet;

/*
 
 
 
 

#1) How to calculate the index between given capcity(0-15th) for 16 capacity -


By using Bitwise AND Operator(&) : -

FORMULA : -

Index = hashcode & (N - 1) =  hashcode & (capacity - 1) = 65864 & 15 = 9th index 

We will always get index between 0th index to 15th index.

Here, N = Capacity of the bucket.
 
 
 Note : Later Introduced the spreadhash concept before calculating the actual index, to avoid if hash collision happened.
 
 Index = spreadHash & (Cap - 1);
 
 Where,  int spreadhash = hashcode^(hashcode >>> 16);  
 
 
 
 
 
 
  
 #2) When we perform the .add() method in HAshSET, how it decides to choose index internally, that can be calculate below -


 FORMULA to decidde the index - by using Spread-Hash where 16 bit shift happen towards right and bitwise AND operator -
 
 Note : Java's HashSet (backed by HashMap) always shifts by 16 bits (hash >>> 16), not by the table capacity -
 
 int spreadhash = hashcode^(hashcode >>> 16);  
 
 
 //To calculate the desire index -
 int index = hashcode & 15;  // Till Java 7, Formula : hashcode & (cap - 1)
 
 //To calculate the desire index, updated formula  -
 int indexUPDATED = spreadhash & 15;  // Java 8 onwards, Formula : spreadhash & (cap - 1)

 
 Note : In Short to calculate the index position for set -
 
 int desiredIndex = ( hashcode ^ (hashcode >>> 16) ) & (capacity - 1) ;  
 
 Now, We will know, how HashSet calculates the index and put the element corresponding to that index in HASHTABLE.
 
 
 
 Internally once we perform the .add() method, this is how index deciding happen internally.
 
 This is the reason HashSet is unordered in nature when elements are inserting in it.
 
 Note : for 'null' elment there is not hash calculation happen, it directly put it to 0th index.
 
 Hash Collision Condition : When JVM wrongly gives same hashCode for two different objects, then two objects will seat in same buket index.
 
 
 
 #3 Practical Getting 'Same Bucket Index' for Two Different Objects : -
 
 # For "PUN" at capacity 128 :- 104 bucket index 
 
 Step-by-Step Three Step Calculation -

1. "PUN".hashCode(): hash = 79593
2. Spread Hash : hash ^ (hash >>> 16) = (79593 ^ (79593 >>> 16)) = 79592
3. Bucket Index  = (79592 & (cap - 1) = 79592 & 127 = 104 Index


# For "Pun" at capacity 128, bucket index is also 104, meaning it collides directly with "PUN" -

Step-by-Step Three Step Calculation -

1. "Pun".hashCode(): hash = 80617.
2. Spread Hash :  hash ^ (hash >>> 16) = (80617 ^ (80617 >>> 16)) = 80616.
3. Bucket Index = (79592 & (cap - 1) = 80616 & 127 = 104 Index
 



When "PUN" and "Pun" both land in bucket 104, Java's HashSet ( internal HashMap) resolves the collision by chaining them into a singly linked list at that bucket index, upgrading to a red-black tree only if the bucket becomes heavily crowded over more than 8-HashCollsion.


Step-by-Step Insertion Flow : -

1. First Insertion ("PUN"):

	• Java calculates bucket index 104.
	• Bucket 104 is empty (null), so Java creates a new Node containing "PUN" (with next = null) and places it directly at table[104].
	
	
2. Second Insertion ("Pun"):

	• Java calculates bucket index 104 and sees that table[104] i.e bucket index 104 is already occupied by "PUN".
	• Hash Check: Java compares the spread hashes (79592 == 80616). Because they do not match, Java knows immediately they are different keys without even calling .equals().
	• Traversal & Linking: Java moves to the next pointer of "PUN". Since it is null, Java attaches "Pun" as the second node in the chain:
	
	
	• (Note: If the spread hashes had been equal, Java would call "PUN".equals("Pun") to confirm whether it is a duplicate to ignore or a distinct key to append.) 






## When It Becomes a Red-Black Tree ("Treeification") :-

A linked list slows lookups down from O(1) to O(n) if too many keys collide in the same bucket. To prevent this, Java 8+ converts the bucket's linked list into a balanced Red-Black Tree (\(O(\log n)\) lookup) when both conditions are met:-

• Bucket Threshold (TREEIFY_THRESHOLD = 8): At least 8 nodes collide in the same bucket (meaning the 9th colliding entry triggers conversion).

• Table Capacity (MIN_TREEIFY_CAPACITY = 64): The overall HashMap table has a capacity of at least 64. Because your table capacity is 128, a collision chain of 9 items in bucket 104 would immediately treeify rather than resize the table.




 */

public class IndexDeciding {

	public static void main(String[] args) {
		
		// How to calculate the index with given capacity -
		
//		For capacity : 16 --> To occupie 0th to 15th index 
//		For capacity : 32 --> To occupie 0th to 31th index 
				
		String city1 = "BLR";
		int hashcode = city1.hashCode();
		
		System.out.println(hashcode); // 65864
		
		//To Calculate index till Java 7 -
		int index = hashcode & 15;  // 15 --> N - 1 ; N is the capacity of HashSet
				
		System.out.println(index); // 8
		
// Note : Till Java 7, they used to calcualte index using index = hashCode & 15; but later they comeup with spreadHash Concept to avoid the hash Collison .
		
		//by using spread Hash -
		int spreadhash = hashcode^(hashcode >>>16);
		System.out.println("spreadhash : "+spreadhash);
		
		int indexUPDATED = spreadhash & 15;
		
		System.out.println(indexUPDATED);// 9th index or position
 
		
		
		
 
		//let's check the index for "CH" for capacity 128 -
		String city2 = "CH";
		
		int hash = city2.hashCode();
		int spreadhash1 = hash ^ (hash >>> 16); // 16 is fixed
		
		//Now final index -
		int desireIndex = spreadhash1 & 127 ;
		System.out.println(desireIndex); //101 position
		

	}

}


class HashCollison {

	public static void main(String[] args) {
		
		// Let's calculate the Bucket Index For "PUN" for 128 Capacity -
		
		 int hash = "PUN".hashCode(); // 79593  -> STEP1
		 int spreadHash = ( hash ^ (hash >>> 16)); // 79592  -> STEP2 
		 int desiredBucketIndex =  spreadHash & (128 - 1); // 104  -> STEP3
		 
		 System.out.println(desiredBucketIndex); // 104 index

		 // Let's calculate the Bucket Index For "Pun" for 128 Capacity -
		 int hash1 = "PUN".hashCode(); // 79593  -> STEP1
		 int spreadHash1 = ( hash1 ^ (hash1 >>> 16)); // 79592  -> STEP2 
		 int desiredBucketIndex1 =  spreadHash1 & (128 - 1); // 104  -> STEP3
		 
		 System.out.println(desiredBucketIndex1); // 104 index
		 
	

		//Note : For "Pun" the Bucket Index is also 104 index, that is collided with "PUNE".
		
		

	}

}
