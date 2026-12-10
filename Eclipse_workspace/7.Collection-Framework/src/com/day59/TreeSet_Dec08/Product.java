package com.day59.TreeSet_Dec08;



//Default : Custom Class i.e this class objects are not comparable -
//Note : Bydefault java custom Objects are not comparable, we need to implements the 'Comparable' Interface and define the compareTo() method there.

//public class Product {
//
//	
//	String productName;
//	String productType;
//	
//	public Product(String productName, String productType) {
//		super();
//		this.productName = productName;
//		this.productType = productType;
//	}
//	
//	
//	
//	
//}

//Now, We will implements the compaable Interface and define the compareTo() method here -

// Note : Comparable Interfac is a Functional Iterface.

public class Product implements Comparable<Product> {

	
	String productName;
	String productType;
	float productPrice;
	
	public Product(String productName, String productType, float productPrice ) {
		
		super();
		this.productName = productName;
		this.productType = productType;
		this.productPrice = productPrice;
	}
	
	

	// compareTo() method always return an integer : +ve num or -ve num or zero.
	@Override
	public int compareTo(Product obj) {
		
		int result = this.productName.compareTo(obj.productName);
		
//		System.out.println(this.productName + " compares with "+ obj.productName);
//		System.out.println("result : "+result); //After comparision at each Steps in Tree Set --> result
		
		//Comaprion with second field, when first fields get equal -
		if(result == 0) {
			
			return this.productType.compareTo(obj.productType);
		}
		
//		Note : int result = obj.productName.compareTo(this.productName);  --> For Reverse Sorting.
		
		return result; // It will either +ve means first one is not right order.
		// negative means first one is right order
		// zero means same so needs to eliminates from Tree.
	}
	
	
	
}
