package com.day61.Map__Dec11;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/*

Set : Allow us to store 

Req : When requirement is storing the key and value, we will use MAo key with value. 

India : New Delhi
Product : Price
State : city 

Set Collections were using MAP Internally.

Set --> 
Map --> 

HashMap Collection follow everything from HashSet Interface, only difference is that It stores the key-value pair at a time.

In HashMap, key must be unique but value could be duplcates.

There is No-Value in HashMap, it just update the value if two keys are same, then if there is no difference in values --> eliminate the second key-value entirely and if values are different then update that key value with updated value.



In Unordered Data STructure how element getting its index : - hashCode & (n-1) 

// Mostly Question from HashMap than HashSet -

Q1. Can you explain internal working of hashMap?
Q2. How does HashMap works?
Q3. How does HashMap put() method works?
Q4. How does get() method works in HashMap ?
Q. set.add() return bolean type --> when true or false ?


Q4. Answer : -

mymap.get("KA") --> BLR

1. Calculate the hashcode for the "KA"
2. Based on hashcode, it will identify the index(7th) where "KA" is stored
3. It check index, and read the value.




*/

public class Driver {

	public static void main(String[] args) {
		
		//In Case of HashSet -
		Set<String> myset = new HashSet<String>(); //uses HashMap Internally
		
		myset.add("xyz"); // Internally hashmap--> myset.put("xyz", "Dummy Object"); 
		
		//In Case of HashMap -
		Map<String, String> mymap = new HashMap<String, String>();
		
		System.out.println(mymap); // {}
		System.out.println(mymap.size()); // 0
		
		mymap.put("KA", "BLR");
		mymap.put("KA", "BLR");
		mymap.put("TN", "CH");
		mymap.put("WB", "KOL");
		mymap.put("WB", "KOL");
		mymap.put("PB", "CHD");
		mymap.put("PB", "CHD2");
		
		System.out.println(mymap); // {PB=CHD, KA=BLR, TN=CH, WB=KOL}
		System.out.println(mymap.size()); // 4
		
		System.out.println(mymap.get("KA")); // BLR

	}

}
