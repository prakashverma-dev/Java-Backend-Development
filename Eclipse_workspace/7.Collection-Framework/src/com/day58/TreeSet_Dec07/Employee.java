package com.day58.TreeSet_Dec07;

import java.util.TreeSet;

// We need to make Object of this class Comparable so we need to implement the compareTo() method by implements the Comparable 'Interface' -
// Note : To add any custom Object to TreeSet, those Object must be comparable.
public class Employee implements Comparable<Employee> {


	@Override
	public int compareTo(Employee obj) { //return +ve or -ve or 0 value.
		
		return 0; // Forcing each time Objects get compare and returns 0 means duplicates hence, set.size --> 1 always.
//		return -1;  // Needed 
//		return +1; // 
	}
	
//Note : When user adding 'null' to TreeSet then internally when comparision works between two Objects, then one object get compare with 'null' and returns 'Null Pointer Exception' as we canot perform with null. hence, TreeSet doesnot support null value as Data to feed.	
}

class Driver1{
	
	public static void main(String[] args) {
		
		//Creating TreeSet of 'Employee' Type only-
		TreeSet<Employee> empTreeSet = new TreeSet<Employee>(); 
		
		//Creating object of 'Employee' Class and Adding each-time new employee to this TreeSet -
		empTreeSet.add(new Employee());  // Get Exception as 'Class Cast Exception' coz we have not implemented compareTo()  method for 'Employee' Class whereas In Case of String Data, 'compareTo()' method has been alreadly implemented in String Class for Comparable Interface.
		empTreeSet.add(new Employee());
		empTreeSet.add(new Employee());
		
		
	}
}


