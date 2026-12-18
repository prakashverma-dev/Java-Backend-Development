package com.day64.CollectionsClass_Dec16;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/*
 
 Q. What is the difference between creating List using ArrayList and Array.asList ?
 
 Array.asList : capacity is fixed in time after crration 
 				static 
 				when we want to create fixed size list
 				if we try to add an element after creation, we get Exception as '
 				we can replace the elements using list.set(2, "WB") but we can not add any extra elements.
 
 ArrayList : size is not fixed			
 			 dyanamic in nature
 
 
  
 Q. What if want to not change the list in collection, what we should do ?
 
 How you make sure no-body can modify your collection.
 
 
 # Collections : It is utility classes for performing some operations over collection framenwork.
 
 Collections.unmodifiableList(<myList>); --> Not that list is read only NOT WRITE Operation.
 

 
 
 
 # Unsupported Operation Exception : Whenever a collection is un-mofificable then if we try to modify the original size vai .add() or .remove() we get this error. 
 
 Example : In Case of -  Array, Arrays.asList(), or Changed any Dynamic List into unmodifiableList via Collections.unmodifiableList(<myList>);   --> we get the 'Unsupported Operation Exception'.
 
 
 # Concurrent Modification Exception  : During changing the size of collection while iteration through loop.

 
 
 
 
 
 */

public class Driver {

	public static void main(String[] args) {
		
//		1st. Dynamic ArrayList with 10 initial capacity -
		List<String> mylist = new ArrayList<String>();
		
		mylist.add("Delhi");
		mylist.add("Bangalore");
		mylist.add("Kashmir");
		
		//To remove or delete an element -
		mylist.remove(1);
		
		System.out.println(mylist);	
		
		
		
		//2nd - Creating fixed size List i.e an Array basically but has Type as 'List' to perform all List operation over Array.
		List<String> list1 = Arrays.asList("BLR", "DL" , "PUNE"); // Fixed Capacity
		
//		list1.add("NWK"); // we will get Exception 'Unsupported Operation Exception'
		
//		list1.remove(0); // We get same 'Unsupported Operation Exception'

		
		list1.set(1, "CH"); // we can update it but we can change the size.
		
		
	
		
//		Q. How we make sure nobody can modify your list ?
		
		List<String> unmodifiedList = Collections.unmodifiableList(mylist);
		
		System.out.println("unmodifiedList :"+unmodifiedList);
		unmodifiedList.add("Himachal"); // "UnsupportedOperationException"
		unmodifiedList.remove(0); // "UnsupportedOperationException"
		

	}

}
