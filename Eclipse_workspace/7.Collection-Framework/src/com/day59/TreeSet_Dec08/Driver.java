package com.day59.TreeSet_Dec08;

import java.util.Set;
import java.util.TreeSet;
/*
 We started with -
 Treeset --> For uniqueness elements in sorting order manner
 
 for sorting with Uniqueness elements we use -
 
ex: sorting by height
tallest(7ft), intermidiates(6ft), smaller(5ft)

Ealier --> equals() : objects are same or not by comapring two object reference. 
"ABC".equals("ABCD") --> false

compare()/compareTo() method --> compare two objects and tells which one is largest, smallest and equal -
smallest --> -1 (first one is smaller)
largest --> +1 (first one is greater)
same --> 0 (both are same)

Ex: "Banagalore".compareTo("mumbai"); --> -44
       "Banagalore".compareTo("mumbai"); --> -44
	"Mysore".compareTo("Mysore"); --> 0


Q. How does TreeMap or Treeset, identify the duplicates ? Has it does not have any Hashing way.

It uses comapreTo() method to indentify and if two objects are equals and returns zero that means that is duplicates and it get indentified?

Q. How does HashSet, indentify the duplicates ? 
Since, It has hashing 
It uses .equals() method to indentify by compare two objects and if it return true that means both are same and duplicates.. By this way it will identify the duplicates.


Note : In String class, compareTo() method is already overridden. Coz It has implemented the 'Comparable<String>' interface' and ovveriden the compareTo() or compare() method in String Class. But In our custom class we dont have so we need to implements 'Comparable' Interface and dvelop the compareTo() method.

Class has to implements the 'Comparable<String>' interface, then Object of this class can not be comparable.

Q. How to check  when two objects are meaningfully equal or not in TreeSet ?
We use compareTo() or compare() method.
 
 
 
 
 
 
 
 
 

 */
//Requirement -
//I want to do Sorting(tree needed) + uniqueness(set needed)   --> TreeSet

public class Driver {

	public static void main(String[] args) {
		
		Product p1 = new Product("iphone18", "electronic", 79000.00f);
		Product p2 = new Product("iphone18", "aelectronic", 79000.00f);
		Product p6 = new Product("zyro", "electronic", 40000.00f);
		Product p3 = new Product("iphone18", "electronic", 79000.00f);
		Product p4 = new Product("samsung20", "electronic", 49000.00f);
		Product p5 = new Product("lgPhone23", "electronic", 39000.00f);
		
		// I will create set of Products -
		Set<Product> products = new TreeSet<Product>(); // TreeSet DataStructure compares the all Objects of Product Class. So it will throw error as 'Class Cast Exception'. 
		
		products.add(p1);
		products.add(p2);
		products.add(p3);
		products.add(p4);
		products.add(p5);
		products.add(p6);
		
//		System.out.println(products); // It had thrown Error as 'ClassCastException' when compareTo() method has not implemented in the Product Class.
		
		//To Read the 'products' object each Item  - we used for-Each which just loop through the each item of Any Data Structure like Array's Items, Set's Item -
		
		for(Product item : products) {
			
//			System.out.println(item); Each Items
			System.out.println(item.productName + " "+ item.productType);
		}

	}

}
