package com.day57.HashSet_TreeFication;

import java.util.HashSet;
/*


Note : We are manually forcing the same hashCode for all the Object inserted to HashSet, in order to achieve the Hash Collision at some particular index.
 
 // All the customers goes to the same bucket index.
 
 Hash Collision : In Hash Collision, at some particular index, more than one node will be created for singly Linkedlist to that bucket index.
 
 
 
 # Treeify/Treefication Feature :- a singly linked list at that bucket index, upgrading to a Red-Black Tree.
 
 When hash Collision at some particular index occures more than 8-times, the Singly LinkedList at that bucket index get coverted to Balanced Tree, with minimum capacity provided to HashSet is 64 or more; below 64 It won't get convert to Balanced Tree, this feature introduced in JAVA8, it called as Treeify or Treefication. 
 
 Treeify feature got introduced in Java 8 version.
 
 Treeify happens/Converstion happenes coz to optimize the better read performance at that collision index, from O(N) to O(LOG N).
  
  
 # O(N) Time Complexity Till Java7 for searching an element at collision Index : -
 
 HashSet Generally have the T.C : O(1) for searching an element. But during more collision at any particular index, the time Complexity get changed to O(N) coz of searching elements in that bucket all elements, It was till Java7 When the SinglyLinkedList doesnot get converted to Tree Nodes or balanced tree.
 
 
 # O(LogN) Time Complexity After Java8 for searching an element at collision Index :-
 
 Due to TreeFication, when at particular index, more than 8 times collsion ocuured and provided minimum capacity 64, then that singly LinkedList Converted into the Balanced Tree and time complexity for searching an element in Treee is O(LogN). Hence, Overall time Complexity when hash Collsion occured more than 8 times get O(LogN) time complexity coz of Balanced tree.
 
 
 
 
 
 
 TreeNode have left, right, hash, key, parent etc.
 
 In Tree, Searching space each time with each step reduced to 50% that why T.C is Log(N).

 
 		
 Un-Treefication : when Hash Collision reduced from 8 elements to 6 then the Balanced Tree get converted back to Singly LinkedList, that is called Un-Treefication. and Here time complexity get back to O(N) for searching an element in Singly LinkedList to that bucket index.
 
 When some structural changes happen then Un-TreeFication happen in real-time.

Q. Why During UnTreefication why to reduce below 6 elements rather 8 for Transition of Balacned Tree to Singly LinkedList ?

 In UnTreeFication, why it should reduce below 6 to get convert back not below 8 coz If we keep 8 then there would a lot transition for LinkedList to Tree or Tree to LinkedList, so to keep sufficient transition during UTreefication; Otherwise, Switching happen too fast. 

	
	
Note : Here, Above Balanced tree is Red Black Tree.  
	
 */


public class Driver {

	public static void main(String[] args) {
		
		
		Customer c1 = new Customer("Prakash", "Verma", "pk@gamil.com");
		Customer c2 = new Customer("Shravya", "Dey", "sd@gamil.com");
		Customer c3 = new Customer("Subham", "Kumar", "sk@gamil.com");	
		Customer c4 = new Customer("Prakash", "Verma", "pk@gamil.com");
		
		Customer c5 = new Customer("Prakash", "Verma", "pk@gamil.com");
		Customer c6 = new Customer("Shravya", "Dey", "sd@gamil.com");
		Customer c7 = new Customer("Subham", "Kumar", "sk@gamil.com");	
		Customer c8 = new Customer("Prakash", "Verma", "pk@gamil.com"); 
		Customer c9 = new Customer("Prakash", "Verma", "pk@gamil.com"); 
		
		//To Stores all customs(10k) in memory in HAshSet -
		HashSet<Customer> customerSet = new HashSet<Customer>(64); // Minimum Capacity to get conervsion from Singly LinkedList to Balanced Tree during Hash Collision more than 8-times.
		
		//Here all object we will create have same hashCode -
		customerSet.add(c1);
		customerSet.add(c2);
		customerSet.add(c3);
		customerSet.add(c4);
		customerSet.add(c5);
		customerSet.add(c6);
		customerSet.add(c7);
		customerSet.add(c8);
		
		customerSet.add(c9); // After adding the more than 8th element or 8 Object In HastSet during hashCollison state at particular index --> The Singly LinkedList for that bucket index get converted to TreeSet.
		
		System.out.println(customerSet.size()); // 

	}

}
