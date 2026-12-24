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

'Comparator' Interface : It has compare() method.


Note : ByDefault Integer, String Classes defined the compareTo() method in the class by extending the 'Comparable' Interface.
						  




compareTo() method compare two strings  --> It compares the first string with next string if small prev, It gives -1 and if large prev gives +1 and if both equal gives 0.  

Note : String Class and Integer Class already implemented compareTo() method, so object of these classes could be easily comparable. But In Case of Custom Class, we need to define the compareTo() method by implements the Comparable Interface to that custom Class. 

If a Class is Not implements the 'Comparable Interface', then the object of that classs can not be comparable.

 
 
 
A < B --> -1  ; A small and B LArger
A > B --> +1 ;  A larger and B small
A = B --> 0 ; Both same

A is prev value
B is next value


compareTo() method has int return Type.



# Example : How these elements get stores in TreeSet and do the sorting operation using CompareTo() method internally ?
 12, 4, 4, 9, 10,1,0,23 

Answer : Firstly we will draw the Self-balancing Binary Seach Tree which is Red-Black Tree for these numbers, When we constructing the Red-Black tree we used compareTo() method to compare new Node value with existing Node -


TreeSet uses a self-balancing binary search tree (Red-Black Tree) and calls compareTo() on each new element against existing nodes from the root down to sort in ascending order and reject duplicates.

When newElement.compareTo(existingNode) runs for Integer values, it returns:

• Negative value : Move left (new element is smaller).
• Positive Value : Move right (new element is larger).
• Zero : Duplicate found — stop and ignore the new element.


# Step-by-Step Insertion Trace (12, 4, 4, 9, 10, 1, 0, 23) -

1. Insert 12
	• The TreeSet is empty, so no compareTo() call is needed.
	• Action: 12 becomes the root node.
	• Current Set: [12]
	
2. Insert 4
	• 4.compareTo(12) \(\rightarrow \) -1 (negative).
	• Action: Move left of 12. Since the left child is empty, insert 4 as the left child of 12.
	• Current Set: [4, 12]
	
3. Insert 4 (Duplicate)
	• 4.compareTo(12) \(\rightarrow \) -1 (move left to 4).
	• 4.compareTo(4) \(\rightarrow \) 0 (equal).
	• Action: Because compareTo() returned 0, TreeSet treats it as a duplicate and discards it.
	• Current Set: [4, 12]
	
4. Insert 9
	• 9.compareTo(12) \(\rightarrow \) -1 (move left to 4).
	• 9.compareTo(4) \(\rightarrow \) +1 (move right of 4).
	• Action: Insert 9 as the right child of 4. (Note: Behind the scenes, the Red-Black Tree performs a rotation here so 9 becomes the new root with 4 on its left and 12 on its right to keep the tree balanced.)
	• Current Set: [4, 9, 12]
	
5. Insert 10
	• 10.compareTo(9) \(\rightarrow \) +1 (move right to 12).
	• 10.compareTo(12) \(\rightarrow \) -1 (move left of 12).
	• Action: Insert 10 as the left child of 12.
	• Current Set: [4, 9, 10, 12]
	
6. Insert 1
	• 1.compareTo(9) \(\rightarrow \) -1 (move left to 4).
	• 1.compareTo(4) \(\rightarrow \) -1 (move left of 4).
	• Action: Insert 1 as the left child of 4.
	• Current Set: [1, 4, 9, 10, 12]
	
7. Insert 0
	• 0.compareTo(9) \(\rightarrow \) -1 (move left to 4).
	• 0.compareTo(4) \(\rightarrow \) -1 (move left to 1).
	• 0.compareTo(1) \(\rightarrow \) -1 (move left of 1).
	• Action: Insert 0 as the left child of 1 (triggers a local Red-Black rotation around 4, 1, and 0).
	• Current Set: [0, 1, 4, 9, 10, 12]
	
8. Insert 23
	• 23.compareTo(9) \(\rightarrow \) +1 (move right to 12).
	• 23.compareTo(12) \(\rightarrow \) +1 (move right of 12).
	• Action: Insert 23 as the right child of 12.
	• Current Set: [0, 1, 4, 9, 10, 12, 23]

Final Result

When you iterate over the TreeSet, it performs an in-order traversal (Left --> Root --> Right) -
Outputting: ✅ [0, 1, 4, 9, 10, 12, 23]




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
//If -ve --> Move Element to Left Side of Current Node
//If +ve --> Move Element to Right Side of Current Node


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
		// -ve --> First one is smaller(What we need i.e sorted)
		myset.add("Bangalore");
		myset.add("Bang");
		
		//compareTo() method --> +ve 
		// +ve --> First one is larger( not sorted)
		myset.add("Bangalore");
		myset.add("Bangalorea");
		
		System.out.println(myset);
		
	}

}


