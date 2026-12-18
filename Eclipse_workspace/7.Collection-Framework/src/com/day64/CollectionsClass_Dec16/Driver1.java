package com.day64.CollectionsClass_Dec16;

import java.util.ArrayList;
import java.util.HashSet;

import java.util.List;
import java.util.Set;

public class Driver1 {

	public static void main(String[] args) {
	

		List<String> list = new ArrayList<String>(); //50% Size increase i.e x0.5 than previous size defined.
		Set<String> myset = new HashSet<String>(); // direct x2 i.e doubled the size when previous threesold get hit or reached of hashSet. 16 capacity(12 TH) ---when hit greater than 12 TH --->  32 capacity(24 TH)
		// when hit greater than 24 TH--->  64 Capacity(48 TH).
		// Threesold calculate by 75% of capacity.

		list.add("BLR");
		list.add("DL");
		list.add("AHM");
		list.add("JP");
		
		myset.add("PK0");
		myset.add("PK1");
		myset.add("PK2");
		myset.add("PK3");
		myset.add("PK4");
		myset.add("PK5");
		myset.add("PK6");
		myset.add("PK7");
		myset.add("PK8");
		myset.add("PK9");
		myset.add("PK10");
		myset.add("PK11");
		myset.add("PK12");
		myset.add("PK13");
		myset.add("PK14");
		myset.add("PK15");
	
		
		
		myset.add("PK16");		
		myset.add("PK17");
		myset.add("PK18");
		myset.add("PK19");
		myset.add("PK20");
		myset.add("PK21");
		myset.add("PK22");
		myset.add("PK23");
		myset.add("PK24");
		
		
		myset.add("PK25");
		
		

	

		/*
		 First Iteration : i = 0
		 0 < 4  --> list.remove(1); --> ["BLR", "AHM", "JP"]
		 and Now, size = 3
		 
		 Second Iteration : i = 1
		 1 < 3  --> list.remove(1); --> ["BLR", "JP"]
		 and Now, size = 2
		 
		 Third Iteration : i = 2
		 2 < 2  --> False --> Exit Loop.
		 
		 Hence, Final List : ["BLR", "JP"]
		 and Now, size = 2
		 
		 */
//		for (int index = 0; index < list.size(); index++) {
//
////			list.remove(1); 
//			myset.add("JPK");
//			
//			
//		}
		
		System.out.println(list); // [BLR, JP]
		System.out.println(list.size()); // 2

	}

}
