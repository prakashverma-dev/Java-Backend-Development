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
		int spreadhash1 = hash ^ (hash >>> 16);
		
		//Now final index -
		int desireIndex = spreadhash1 & 127 ;
		System.out.println(desireIndex); //101 position
		
		
		// Let' calculate the Bucket Index For "PUN" -
		 int hashcodee = "Pun".hashCode();
		 int desiredIndex = ( hashcodee ^ (hashcodee >>> 16))  & (128 - 1) ;
		 System.out.println(desiredIndex); // 104 index

		// For "Pun" the Bucket Index is also 14 that is collided.


	}

}
