package com.day56.SetCollection;
/*
 
 /Q. What is the Contract between equals() and hashCode() ?
		
	We have two contract between equals() and hashCode() in Java -
	
	  i. If both object content meaningfully same --> hashCode must be same.
	 ii. If two object hashCode is same then --> Those object may be or may not be equal.
				 Two Object may equals  --> Both Objects are same
				  Two Object may not equals --> Has collision happened (JVM returned same hashCode for two different objects).
				  
				  
		
//		Ex: String class already maintaining this contract, When we writting code we need to maintain this contract.
		
		String s1 = "Prakash";
		String s2 = "Prakash";
		
	
		
//		Q. How do you override the .equals() for custom Class.
		
//		Q. Return type of '.equals() and .hashCode() ?
		
//		.equals() --> boolean
//		.hashCode() --> int
		
		
//		Note : Other than String Class, For Custom Class , we must need to override the hashCode() and .equals() methods in order to satify the contract between them to not break hashing based equality for our user-defined classes.
		
		
//		Note : If Hash Collision happen more than 8 times at a perticular index, linkedList converted to Balanced Tree, this feature introduced in JAVA8, it called as Treeify.
		
//Treeify/Treefication : If at pertidcular index and minimum capacity is 64 and above, If I am forcing the Hash collision more than 8 times at tht index, then existing LinkedLIst at perticaular index will get converted to Balanced Tree.
		
// Un-Treefication : when Hash Collision reduced below 8 to 6 then Balanced Tree get converted back to Linked List.e
 
 
 */
public class Driver1_Contract {

	public static void main(String[] args) {
		
		String s1 = "Prakash";
		String s2 = "Prakash";
		
		
//		NOte : Other than String Class, .equals() method checks the refferenc address of two objects as same as what == operator does for two object cases which is bydefault of == for objects.
		
//		#Now We indentify two Objects are meaningfully same or not - using .equals() methods - 
		
		System.out.println(s1.equals(s2)); // true
		
		System.out.println(s1.hashCode()); // 1342439722
		System.out.println(s2.hashCode()); // 1342439722  // Same hashcode
		
		
		String s3 = "Prakash";
		String s4 = "Prakash Verma";
		
		System.out.println(s3.equals(s4)); // false as both object meaningfully not same.

	}

}
