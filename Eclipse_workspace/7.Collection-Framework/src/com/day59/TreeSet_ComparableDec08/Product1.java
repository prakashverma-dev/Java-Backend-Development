package com.day59.TreeSet_ComparableDec08;

import java.util.Set;
import java.util.TreeSet;

/*
 
 # When We are working with Custom Class with TreeSet without Implementing the Comparable Interface - Cast Class Exception :-
 
 If we try to add an Object of that class, we will get the 'Class Cast Exception' coz we have not implements the 'Comparable' Interface to that class and didnit define its compareTo() method in it..so when we added only the first object into the treeSet then it will throws the 'Cast Class Exception' coz It can not able to do compare two Objects and do sorting as per TreeSet implemented internally - 
 
 products.add(new Product1("iphone18", "electronic", 79000.00f)); --> thrown Exception as 'ClassCastException' when compareTo() method has not implemented in the Product Class the reason Treeset didnt able to do compare and sorting of objects of Product Class.
 
 
 Note : ByDefault Custom Class are not comparable coz we have not define Comparable Interface's comparaTo() method for TreeSet which need this.
 
 
 
 # With Implementing the Comparable Interface which having compareTo() method : -
 
 
 Now, When we will add the objects to the TreeSet, it will be comparable and we will not throw any Exception as Cast Class Exception. 
 
 Coz Here, Objects of Product Class attributes ready eneough to compare each other.
 
 
Note : 'Comparable Interface' is the Functional Interface.
 
 
 */







//Task: Do the sorting of Custom Product Class Details based on productName or ProductType with nullifying the duplicates -
// Want to do Sorting(tree needed) + Uniqueness(set needed)   --> TreeSet Data Structure Needed.


//Before : Product Class without implementing the 'Comparable' Interface which having its compareTo() method  -
class Product {

	String productName;
	String productType;
	float productPrice;
	
	public Product(String productName, String productType, float productPrice ) {
		
		super();
		this.productName = productName;
		this.productType = productType;
		this.productPrice = productPrice;
	}
	
	
}

//After : Now, We will implements the 'Comparable Interface' which having the compareTo() method, so all the Objects having attributes get comparable with each other by TreeSet Data Structure  -
class Product1 implements Comparable<Product1> {

	
	String productName;
	String productType;
	float productPrice;
	
	public Product1(String productName, String productType, float productPrice ) {
		
		super();
		this.productName = productName;
		this.productType = productType;
		this.productPrice = productPrice;
	}
	
	
	// Defining the comparaTo() method by Overriding it -
	// compareTo() method always return an integer : +ve num or -ve num or zero.
	// Performing the compareTo() based on ProductName only as of now, If we want to do compare on all fields then we need to just sum it with + so as result we will get the resultant +ve integer or -ve interger or zero.
	@Override
	public int compareTo(Product1 obj) {
		
		int result = this.productName.compareTo(obj.productName);
		
		System.out.println(this.productName + " (next) - Compared Against - (prev) "+ obj.productName);
		System.out.println("Result : "+result); //After comparision at each Steps in Tree Set --> result
		
		//In General, If first field is same, then we will perform the compareTo() based on second field -
		if(result == 0) {
			
			return this.productType.compareTo(obj.productType);
		}
		
//		Note : int result = obj.productName.compareTo(this.productName);  --> For Reverse Sorting of Product Name.
		
		return result; // It will either +ve means first one is not right order.
		// negative means first one is right order
		// zero means same so needs to eliminates from Tree.
	}
		
	
}




class Driver1 {

	public static void main(String[] args) {
		
		Product1 p1 = new Product1("iphone18", "electronic", 79000.00f);
		Product1 p2 = new Product1("iphone18", "aelectronic", 79000.00f); // duplicate Product name
		Product1 p6 = new Product1("zyro", "electronic", 40000.00f);
		Product1 p3 = new Product1("iphone18", "electronic", 79000.00f);
		Product1 p4 = new Product1("samsung20", "electronic", 49000.00f);
		Product1 p5 = new Product1("lgPhone23", "electronic", 39000.00f);
		
		// Creating TreeSet of 'Product1' -
		Set<Product1> products = new TreeSet<Product1>(); 
		
		products.add(p1); // Exception(BEfore) : Class CAST Exception, when we didnt have define the compareTo() method in our custom class 'Product1'.
		products.add(p2);
		products.add(p3);
		products.add(p4);
		products.add(p5);
		products.add(p6);
	
		
		//To Read the 'products' object each Item  - we used for-Each which just loop through the each item of Any Data Structure like Array's Items, Set's Item -
		
		for(Product1 item : products) {
			
//			System.out.println(item); Each Items
			System.out.println(item.productName + " "+ item.productType);
		}

	}

}

