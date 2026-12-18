package com.day56.HashSet_CreationDec03;
/*
 
 Q. What is the Contract between equals() and hashCode() ?
		
	--> We have two contract between equals() and hashCode() in Java -
	
	  i. If both objects are meaningfully same/equal(means Content Same) --> hashCode must be same for both Objects("BLR".hashCode() --> 243243)
	  
	 ii. If two objects has same hashCode then --> Those Two objects may be equal or may not be equal.
				a) Two Objects may equals  --> Both Objects are same i.e content Same/Meaningfully Same
				b) Two Objects may not equals --> Hash collision happened (coz JVM returned same hashCode for two different objects).
				  

				  
Q. What will happen if we don't maintain the contract between equals and hashCode, what will happen ?
	
Answer : Hashing based collection may not work as expected.(Uniquiness and O(1) Time Complexity may not work as expected).


		
Note : String class already maintaining this contract, When we writting code we need to maintain this contract. So String class already overridden the .equals() and hashcode() vice-versa.
	
	

		
		
 
 
 
 
 
 
 */
public class Driver1_Contract {

	public static void main(String[] args) {
		
		String s1 = "Prakash";
		String s2 = "Prakash";
		
		
//		NOte : Other than String Class, .equals() method checks the refferenc address of two objects as same as what == operator does for two object cases which is bydefault of == for objects.
		
//		# Now We will identify two Objects are meaningfully same or not - using .equals() methods - 
		
		//Condition 1 Check -
		System.out.println(s1.equals(s2)); // true --> meaningfully same/equal
		
		System.out.println(s1.hashCode() +" , "+ s2.hashCode()); // 1342439722 ,  1342439722  // Same hashcode

		
		// Meaningfully not same two below Objects, Example -
		String s3 = "Prakash";
		String s4 = "Prakash Verma";
		
		System.out.println(s3.equals(s4)); // false as both object meaningfully not same.
		System.out.println(s3.hashCode() +" , "+ s4.hashCode()); // 1342439722 ,  210474465  --> different hashcode

	}

}
