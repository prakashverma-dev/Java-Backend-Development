package com.day59.TreeSet_ComparableDec08;

import java.util.Set;
import java.util.TreeSet;
/*

 TreeSet -->


compare()/compareTo() method --> compare two objects and tells which one is largest, smallest and equal -
smallest --> -1 (first one is smaller i.e sorted)
largest --> +1 (first one is greater i.e not sorted)
same --> 0 (both are same)


compareTo() : It the method of 'Comparable' Interface.
compare() : It the method of 'Comparator' Interface.


Ex: 	System.out.println("Mumbai".compareTo("Bangalore")); // +ve --> 11 -> Not Sorted
		System.out.println("Bangalore".compareTo("Mumbai")); // -ve --> -11 -> Sorted
		
		System.out.println("Mysore".compareTo("Mysore")); // 0 -> treeSet will 'Skip'.


Note : In String class and Integer Class, compareTo() method is already defined there. Coz It has implemented the 'Comparable' interface' to String Class and Integer Class. But In our custom class we dont have so we need to implements 'Comparable' Interface and define the compareTo() method. Same goes to Interger Class.



If a Class doesnot implements the 'Comparable' interface, then Object of that class can not be comparable in TreeSet Data Structure.






Q. How does TreeMap/TreeSet Identify the duplicates ? Has it does not have any Hashing way ?

It uses comapreTo() method to identify and if two objects are equals and returns zero that means that is duplicates.


Q. How does HashSet, indentify the duplicates ? 
Since, It has hashing Concept.
It uses .equals() method to indentify by compare two objects and if it return true that means both are same and duplicates.. By this way it will identify the duplicates.


Q. How to check when two objects are meaningfully equal or not in TreeSet ?
  We use compareTo() or compare() method.
 

 
 ## In Java, any class that implements the java.lang.Comparable<T> interface provides a built-in compareTo() method to define its natural ordering.
 
 
All primitive wrapper classes, String, BigDecimal, BigInteger, and standard java.time classes already implement Comparable and support compareTo() out of the box.

1. Primitive Wrapper Classes (java.lang)

	All wrapper classes compare values numerically (or logically for booleans):
	• Byte, Short, Integer, Long
	• Float, Double
	• Character (compares based on Unicode values)
	• Boolean (false is considered less than true)

2. Text/String Class & Large Numbers

	• String (java.lang): Compares strings lexicographically (alphabetically based on Unicode values).
	• BigInteger & BigDecimal (java.math): Compares exact numerical values regardless of scale (e.g., 2.0 and 2.00 return 0).

3. Date & Time Classes (java.time & java.util)

	• Modern API (java.time): LocalDate, LocalTime, LocalDateTime, ZonedDateTime, OffsetDateTime, Instant, Duration, and Period all compare chronologically.
	• Legacy API (java.util): Date, Calendar, and Timestamp (java.sql) also implement Comparable.


4. Other Common Standard Classes

	• UUID (java.util): Compares two UUIDs based on their most significant and least significant bits.
	• File (java.io) & Path (java.nio.file): Compares file paths lexicographically (system-dependent on case sensitivity).
	• URI (java.net): Compares URI components lexicographically. (Note: URL does not implement Comparable)
	• Enum (java.lang): Every enum you create automatically implements Comparable and compares constants in the exact order they are declared.

Quick Code Example :Because these classes support compareTo(), you can sort lists containing them directly without writing custom logic -


	List<LocalDate> dates = Arrays.asList(
	    LocalDate.of(2026, 12, 25),
	    LocalDate.of(2026, 1, 1)
	);
	
	Collections.sort(dates); // Uses LocalDate's built-in compareTo()
 
 
 
 

 */

public class Driver{
	
	public static void main(String[] args) {
		
		Set<String> treeSet = new TreeSet<String>();
		
		treeSet.add("Bangalore");
		treeSet.add("Mumbai");
		treeSet.add("Mysore");
		treeSet.add("Delhi");
		treeSet.add("Punjab");
		treeSet.add("Mysore");
		
		// "Mumbai" will compare agains "Bangalore" -
		System.out.println("Mumbai".compareTo("Bangalore")); // +ve --> 11 -> Not Sorted
		System.out.println("Bangalore".compareTo("Mumbai")); // -ve --> -11 -> Sorted
		
		System.out.println("Mysore".compareTo("Mysore")); // 0 -> treeSet will 'Skip'.
		
		
		
	}
}






