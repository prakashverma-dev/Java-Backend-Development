package com.day51.ArrayList__Nov25;

import java.util.ArrayList;

public class ExampleArrayList {

	public static void main(String[] args) {
				
		
//			Suppose city size we assume is 100 Initially, we define the ArrayList with 100 Capacity -
			
			ArrayList<String> city1 = new ArrayList<String>(100); // 0 to 99th index alloted in HEAP memory.
			
			System.out.println("City size : "+city1.size());
			
			
			city1.add("Kolkata"); //Size occupie till 100 Item(0 to 99th index available)
			city1.add("Delhi");
			city1.add("Banagalore");
			city1.add("Asam");
			city1.add("Delhi");
			
//			Note : After 101 element it size get increase with 50% i.e 150 size(0th - 149th index) will alloted.
			
			
			
			System.out.println("City size : "+city1.size());
			System.out.println("Cities : "+city1);

	}

}
