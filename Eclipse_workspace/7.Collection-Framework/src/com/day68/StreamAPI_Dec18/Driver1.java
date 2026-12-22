package com.day68.StreamAPI_Dec18;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

// Task2 : Find out the city name whose length is more than 7 -

// Normal for-loop : it is not fast
public class Driver1 {

	public static void main(String[] args) {
		
		List<String> cities = Arrays.asList("Bangalore", "Mumbai", "Hyderbad", "Ahemdabad", "Musore", "Chennai", "kolkata" );
		
		
		
		//Intermediate Operations : It gives another stream Object, we can further chain it and apply some more operation. ex: stream.map(), stream.filter(), stream.sort()
		
		// It takes stream as input and apply processing logic and return another streams.
		
		
//		Note : 'find out' --> filter() method use 
		
		
List<String> output = cities.stream().filter(word -> word.length() > 7).collect(Collectors.toList());
		
System.out.println(output);
	

	}

}
