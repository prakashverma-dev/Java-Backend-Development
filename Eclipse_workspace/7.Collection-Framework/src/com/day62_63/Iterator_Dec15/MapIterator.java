package com.day62_63.Iterator_Dec15;


import java.util.HashMap;
import java.util.Iterator;
import java.util.Map.Entry;
import java.util.Map;
import java.util.Set;

/*
 Since, Map Interface is not part of Collection Interface so we can not use Iterator method here.
 
 
 To use we need to convert Map to Set Entries - using mymap.entrySet() method.
 
 Note : Since,  Map interface in Java does not implement Iterable, you cannot call iterator() directly on a Map. Instead, you obtain an Iterator through one of the map's collection views: entrySet(), keySet(), or values()
 
 

 # Advantage of Iterator in Collection Framework :-
 
We can Safely Removing any particular Entries During Traversal : The primary reason to choose an explicit Iterator over a standard for-each loop is safe modification. Calling map.remove(key) inside a for-each loop triggers a ConcurrentModificationException, whereas calling iterator.remove() safely deletes the current entry.
 
 
 
 
 */
public class MapIterator {

	public static void main(String[] args) {
		
		Map<String, String> capital = new HashMap<String, String>();
		
		capital.put("WB", "Kol");
		capital.put("KA", "BLR");
		capital.put("TN", "CH");
		capital.put("INDIA", "NDL");
		
		//converting the map to set of Entries : map --> set --> apply iterator now
		Set<Entry<String, String>> setCapital = capital.entrySet(); // Entry created to store the elements
		
		//Now using Iterator method over set -
		Iterator<Entry<String, String>> i = setCapital.iterator();
		
		while(i.hasNext()) {
			
//			System.out.println(i.next()); // WB = Kol and so on...
			
			//to print keys and value seperately -
			Map.Entry<String, String> setEntry = i.next();
			
			System.out.println(setEntry.getKey() +" : "+setEntry.getValue());
		}
		
		//To Shift the cursor to again to start -

		i = setCapital.iterator(); //  Re-create the iterator so it starts from the beginning again
		
		
		// Safely Removing any partuclar Entries During Traversal --> removing : "TN" -
		while(i.hasNext()) {
			
			if(i.next().getKey().equals("TN")) { // we use .equals() in string to compare the value of two strings
				
				i.remove();
			}
		}
		
		System.out.println(capital);
		
//		Note : You should use .equals() instead of == to compare Strings in Java.
//			   By Using == compares memory references rather than text content.

	}

}
