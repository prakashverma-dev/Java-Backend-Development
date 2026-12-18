package com.day62_63.Iterator_Dec15;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Set;

/*
 
 # Iterable Interface  It is the root interface for all Collection Interface. It is use to iterate the through the collection item one by one uing i.hashNext() -
 
 It has 'iterator' method to perform the iteration or looping over the Collection list -
 
 
 Note : Set Interface and List Interface only iterable but Map Interface is not part of Iterable.
 
 Note : Anything under collection INterface all are Iterable. Since, Map Interface is under the collection interface so it is not iterable.
 
 
 Methods of Iterable Interface -
 
 Iterator()  
 hasNext()  --> return boolean
 next()  --> return data
 
 
 
 
# List Iterator : if requirement is to move/iterate in both direction(forward and backward), we can use it.
 
 It works only with List Collection.

 
 
 
 #Use of ListIterator : Introduced in Java 1.2, ListIterator is a specialized cursor exclusively for List implementations (such as ArrayList and LinkedList). It is used when you need fine-grained control over list traversal and mutation.
 
 
• Bidirectional traversal. Move forward using hasNext() / next() and backward using hasPrevious() / previous().

• In-place modification. Safely insert new elements (add()), replace the current element (set()), or delete elements (remove()) during iteration without triggering a ConcurrentModificationException.

• Index tracking. Retrieve the exact cursor position at any point using nextIndex() and previousIndex().


 
# Split Iterator : It introduces in Java1.8, It uses for proccessing huge data.
 
 Example : 
 
 100k elements --> 60k elememts + 40k elements --> itr1 + itr2
 
 It works in partiction, It divide into two parts, usually in two parts it may be unequal.
 
 For parellel proccessing, it introduced.
 
 
 
 
# Use of Spliterator

Introduced in Java 8, Spliterator (short for Splittable Iterator) works with collections, arrays, and the Java Stream API. It is designed to break large data sources into smaller chunks for multi-threaded execution.

• Parallel processing. Partition a data source into independent sub-parts using trySplit() so multiple threads can process chunks concurrently.
• Combined check-and-fetch. Use tryAdvance(Consumer) to check if an element exists and immediately process it in a single method call, reducing overhead.
• Bulk traversal. Process all remaining elements sequentially in one go using forEachRemaining(Consumer).
• Metadata and sizing. Inspect structural properties (like SORTED, DISTINCT, ORDERED) via characteristics() and check remaining elements via estimateSize() to help streams optimize execution
 
 
 
#Summary : ListIterator is used for bidirectional traversal and in-place modification of List collections, whereas Spliterator (Split Iterator) is used for partitioning data sources to enable efficient parallel processing and bulk traversal.
 
 
 
 
 
 
 # Advantage of Iterator : -
 
 while using iterator we can perform any activity to any elment while iterator like deleting or actions or checking.
 
 
 */
public class Driver {

	public static void main(String[] args) {
		
		
		//a) For List Interface -

		List<String> products = new ArrayList<String>();
		
		products.add("Iphone17");
		products.add("Iphone17");
		products.add("Iphone12");
		products.add("Iphone7");
		products.add("Iphone14");
		products.add("Iphone18");
		products.add("Iphone9");
		
		//Using Iteratable Inyterface to Loop -
		
		Iterator<String> i = products.iterator();
		
//		Iterable<String> i = products.iterator(); // check if the element is available or not --> it works in forward direction
		
		while(i.hasNext()) { //It works like pointer called cursor to check each next element
			
			String currentProduct = i.next();	 //getting the current element.
			
			System.out.println(currentProduct);
		}
		
		
		//using classic for-loop -
		System.out.println("-------classic for-loop ---------");
		for(int i1 = 0; i1<products.size(); i1++) {
			
			System.out.println(products.get(i1));
		}
		
		
		//using classic for-each -
		for(String element : products) {
			
			System.out.println(element);
		}
		
		System.out.println("-----foreach using lambda expression -------");
		products.forEach(element-> {
			
			System.out.println(element);
		});
		
		
		
		
		//b) For Set Interface -
		System.out.println("--------set List -------");
		
		Set<String> mobiles = new HashSet<String>(); // Unordered
		
		mobiles.add("Redmi");
		mobiles.add("Iphone");
		mobiles.add("Samsung");
		mobiles.add("Motorola");
		
		Iterator<String> itr = mobiles.iterator();
		
		while(itr.hasNext()) {
			
			System.out.println(itr.next());
			
		}
		
			
	
	}
	
}


class BiDirectionalIterator{
	
	
	public static void main(String[] args) {
		

		List<String> products = new ArrayList<String>();
		
		products.add("Iphone17");
		products.add("Iphone17");
		products.add("Iphone14");
		products.add("Iphone18");
		products.add("Iphone9");
		
		
		//using ListIterator : It works only with the List -
		
		// 1. Obtain the ListIterator (starts at index 0)
		ListIterator<String> i = products.listIterator();

		
        // 2. Forward Traversal
        System.out.println("Forward Traversing:");
        while (i.hasNext()) {
        	
			String currentItem = i.next();
			System.out.println(currentItem);    	

        }

        // 3. Backward Traversal (Note : cursor is now at the end**)
        System.out.println("Backward Traversing :");
        
        while (i.hasPrevious()) {
        	
			String prevItem = i.previous();
			System.out.println(prevItem);
        }
        
        //For Backward Traversal In One go without going forward first, pass the list's size as the starting index to ListIterator() -
        System.out.println("Backward Traversing In GO :");
		ListIterator<String> itr = products.listIterator(products.size());
		
		while(itr.hasPrevious()) {
			
			System.out.println(itr.previous());
		}

        
	}
}
 
