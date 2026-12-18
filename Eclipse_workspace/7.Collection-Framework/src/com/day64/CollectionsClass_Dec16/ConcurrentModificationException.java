package com.day64.CollectionsClass_Dec16;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
/*
  Q What is Fail Fast Collection and Fail Safe in Java ?
 
 
 Fail Fast : If you are trying to remove or add an element while collection is being iterated i.e we try to change the structure of collection i,e modify the collection during iteration, it will throw an Exception - This Exception comes under the Fail Fast.
 
 
 
 # Concurrent Modification Exception : During iteration when we try to modify the structure or size of collection, we get this Exception. -- This approach called as 'Fail-Fast'.
 
 
 Fail-Safe : While being iterated when allow to do modification of Collection, which can done through CopyOnWriteArrayList Class and theree is no modCount count.
 
 Basically it maintain the seperate copy of list, to avoid Concurrent Modification Exception.
 
 
 
Note :  modCount : how many times we add or remove element --> size changed, coz set() will update in-place eleemnts --> no size change.
 */

public class ConcurrentModificationException {

	public static void main(String[] args) {

		List<String> list = new ArrayList<String>();

		list.add("Delhi");
		list.add("Banalore");
		list.add("Gurugram");
		list.add("Ahmedabad");// modCount = 4, expectedModCount = 4

		// Let's Iterator use -
		Iterator<String> itr = list.iterator();
		while (itr.hasNext()) { // always checks : modCount == expectedModCount then works else throw
								// 'Concurrent Modification Exception'

			System.out.println(itr.next());

			// If we try to remove direct list while iteration - Fail Fast Category
			list.remove(2); // After this modCount Updated as modCount = 5 (i.e one modification operation
							// happened)
			
			// If we try to remove list element through iterator - Fail Safe Category and removes last element.
			itr.remove();// removes the last element.

			// Exception 'Concurrent Modification Exception'

		}

	}

}
