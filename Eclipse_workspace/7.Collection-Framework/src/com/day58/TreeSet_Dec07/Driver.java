package com.day58.TreeSet_Dec07;

import java.util.Set;
import java.util.TreeSet;

/*
 
TreeSet --> Requirement : What if I want to store elements in sorted Order(ascending order) with no duplicacy.

It is internally backed by TreeMap. when we perform set.add("BLR") --> set.put("BLR", "PRESENT");

A TreeSet is a Set Interface Implementation i.e TreeSet Class implements the 'Set' Interface.

TreeSet uses Red-Black Tree(a self-balancing Binary Search Tree) to store elements internally which carries four things in a node -

  color, left node, data/key, right node ; Here color is the color of the node.

Treeset uses Red-Black Tree to achieve the O(Log N) time complexity for insertion, deletion and Lookup i.e searching element in the TreeSet.

TreeSet doesnot uses any hashing Mechanism to Sort Elements in ascending order, It uses the compareTo() method to sort elements in nature order.
 
TreeSet provides the uniqueness i.e No duplicacy element and inserted element get sorted automatically in ascending order.

TreeSet doesn't allow any 'null' value, It will throw an Exception as 'Null Pointer Exception'.


Note : TreeSet doesnot have any Capacity and No Hashing Concept, so no role of hashCode() method.


TreeSet keeps its elements sorted automatically bydefault in ascending order for numbers and Alphabetically(as It compares the ASCII value, 65 is the ASCII value fo A).



treeSet.add("BLR") --> It adds the elements with natural sorting with O(LogN) time Complexity also same for Loop up and getting an element from TreeSet.






# How TreeSet Works To Sort Elements Internally without using hashing Mechanism :- TreeMap uses natural ordering(by using Comparable Interface) and custom Ordering(By using Comparator Interface ) to keep keys or data sorted -

'Comparable' Interface :  It has compareTo() method which has to be implemented by those classes who will use it via implements.
						  ByDefault Integer, String Classes defined the compareTo() method in the class by extending the 'Comparable' Interface.
						  
'Comparator' Interface : It has compare() method

compareTo() method compare two strings  --> It compares the first string with next string if small prev, It gives -1 and if large prev gives +1 and if both equal gives 0.  


A < B --> -1  ; A small and B LArger
A > B --> +1 ;  A larger and B small
A = B --> 0 ; Both same

A is prev value
B is next value


compareTo() method has int return Type.


# Time Complexity Ananlysis of HashSet and TreeSet : -

Ex: Suppose, 500 elements are There. Need to Add an element or search an element  -->

Tree Set --> O(Log N) --> Among 500 elements, 250 element needs to scan --> Slow --> Logarithmic Time Complexity.
Hash Set --> O(1) --> Among, only 1 element needs to scan --> Fast --> constant Time Complexity


Assumming, There is likely not all Hash Collision, in case of HashSet, else Time Complexity would be O(N).







Note : Whenever 'hash' word comes -

HashSet, 
LinkedHashSet

HashMap, 
LinkedHashMap

For These four classes, All Core Functionality will be same.

> Hash Collision Concept
> Bucket Index Calculation
> Randomness stores data coz bucket index calculation.
> Time Complexity to search an Element will O(1) without Hash Collision.
> Capacity Size Same 16 etc.
> Treeify and Un-Treeify Features
> Re-Hashing Calculation Remain Same
> ThreeShold remain Same
 
 
 
 Q. What will happen when we will add the custom Object to TreeSet ?


// In TreeSet, Each elements or Objects adds how the Data get sorted and unique in elements coz TreeSet does internally comparision of each Object with next Object and perform the sorting here by returning either 0 or +ve or -ve value.

//If zero --> Duplicate emeplement --> Discard
//If -ve --> No Need to swap Elements--> increase counter
//If +ve --> Need to swap eleemnts --> 


Red Black Tree(RBT)
Balanced Tree



Note :  Java does not have a general-purpose Tree class in its standard collections framework, though it provides specialized tree-backed collections and UI tree classes -

 
Tree-Backed Collections (java.util) : If you need sorted data, fast lookups, or priority ordering, Java includes built-in collections powered by trees under the hood :-

• TreeMap. Implements a self-balancing Red-Black tree to store key-value pairs sorted by key, guaranteeing (O(log n)) time for basic operations.

• TreeSet. Stores unique elements in sorted order using a TreeMap internally.

• PriorityQueue. Implements a binary heap (a complete binary tree) to keep the smallest or largest element at the head.
• ConcurrentSkipListMap / ConcurrentSkipListSet. Thread-safe sorted collections (technically skip lists rather than trees, though they offer similar (O(log n)) sorted operations).
(Note: While TreeMap and TreeSet use trees internally, they hide the node structure—you cannot traverse parent/child pointers directly.)



 */
public class Driver {
	
	public static void main(String[] args) {
		
		// TreeSet for Integer Data -
		Set<Integer> mynum = new TreeSet<Integer>(); // Uses Red-Black Tree Internally which is backed by TreeMap.
		
		mynum.add(12);
		mynum.add(4);
		mynum.add(4); // Duplicates
		mynum.add(9);
		mynum.add(10);
		mynum.add(1);
		mynum.add(0);
		mynum.add(23);

		System.out.println(mynum);
		
		
		// TreeSet for String Data -
		Set<String> myset = new TreeSet<String>();//  O(logN) Time Complexity for TreeSet. coz Searching space get reduced to 50% down each step.
		
		myset.add("XYZ");
		myset.add("BLR");	
		// "XYZ" compare "BLR" --> +1 as XYZ is bigger than BLR	 
		
		myset.add("BLR"); // No Duplicate allowed.
		myset.add(null); // will throw an Exception as 'Null Pointer Exception'
		myset.add("DEL");
		myset.add("PUN");
		myset.add("CH");
		myset.add("ABC");
		myset.add("ABCD");
		myset.add("HYD");
		
		//compareTo() method --> 0 --> Duplicates
		//Zero --> same
		myset.add("Bangalore");
		myset.add("Bangalore");
		
		//compareTo() method --> -ve 
		// -ve --> First one is smaller(What we need)
		myset.add("Bangalore");
		myset.add("Bang");
		
		//compareTo() method --> +ve 
		// +ve --> First one is larger
		myset.add("Bangalore");
		myset.add("Bangalorea");
		
		System.out.println(myset);
		
	}

}


