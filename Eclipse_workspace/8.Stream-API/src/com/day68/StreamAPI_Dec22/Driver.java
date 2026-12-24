package com.day68.StreamAPI_Dec22;


import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

/*
 
 # Stream API : - It is used to proccess the data only in form of chunks of streams for fast data retrival and better user experience -
 
 streams : chunks of data
  			sequence of data that continuously coming.
 
 
 # Collection vs Stream API -
 
 Collection : To store the data only
 		
 Stream API : Process the data,works closely with Collections
 
 //Requirement : Find the city name starts with 'M' -

 
 
 Options : i) using classis for-loop to iterate and get it : Not memory efficient and not fast 
 		ii) using Stream API : from Java8 onwards, Very fast, uses Lambda Express, only works with Collection Class.
 		streams are lazy.
 
 
 stream() : Convert your collection Object into stream object -
 
 	Stream<String> streams = mylist.stream(); // Returns a sequential Stream with this collection as its source.
 
 Now, I can apply any stream operation -
 
 
 
 # Map() Method Over StreamObject : It will transform all elements of streams element from one state to another state(X -> x)
 
 Output size remains same as input size
 
 10 elements --> map() --> 10 elements
 
 
 
 
 #Filter() method over streamObject : It will apply some condition over all stream elements and transform it into desire output -
 (X+2 --> y)
 
  Output size get changed as input size
  
  10 elements --> filter() --> 2 elements
  
 # Stream API Processing go through two Operation Phases : - 
  
  a) Intermediate Operation :- It gives another stream Object, we can further chain it and apply some more operation. ex: stream.map(), stream.filter(), stream.sort()

It takes stream as input and apply processing logic and return another streams as output.
		
  
  streamObject ---> map() --> streamObject
  streamObject ---> filter() --> streamObject
  so on..
  
Intermediate Operation can be called multiple times.
Intermediate Operation is lazy in nature.
It is chain of the Stream Processing.

'lazy'  : It is always implemented to improve the perfromance
 
It can have n-no of operarion in between, called as chaining.
 
 b) Terminal Operation : It will terminate the stream, In one pipe line there woiuld one termianl operation.
 
 
 streamObject ---> collect() --> result output
 
 It takes streamObject as input and gives result as desired collection object.
 	
 It wiill be called once.
 
	
# Filter First Approach : It uses to improve the performance.
 
 
 */

public class Driver {

	public static void main(String[] args) {
		
		//Storage -> Collections used to store data in-memory space for processing further
		List<String>  mylist = new ArrayList<String>();
		
		mylist.add("BLR");
		mylist.add("DELHI");
		mylist.add("PUNE");
		mylist.add("BLR");
		mylist.add("Mumbai");
		mylist.add("Ahmedabad");
		mylist.add("Mysore");
		
		
		//processing -> business logic (using for-each loop) -
		for(String city : mylist) {
			
			if(city.startsWith("M")) {
				
				System.out.println(city);

			}
		}

		
		
		
		// processing -> from JAVA 8 onwards, using STREAM API -
		Stream<String> streams =  mylist.stream(); // converting collection object into stream Object to apply all stream logics/methods
		
		 System.out.println(streams);

			
		// Transforming all Elements of 'streams' Object into the lower cases - using map() method -
		Stream<String> streamsUpperCase = streams.map(city -> city.toLowerCase()); //we get the Stream Object
			System.out.println(streamsUpperCase);

		// One More transforming by filter() method - to get only streams which are starts with 'm' -
			Stream<String> streamsOutput = streamsUpperCase.filter(city -> city.startsWith("m"));	
		
		// Collect all produced stream Object elements into again back into any Collection -		
		List<String> result = streamsOutput.collect(Collectors.toList());
		System.out.println(result);

		
	}

}



//Task2 : Find out the city name whose length is more than 7 -

//Normal for-loop : it is not fast
class Driver1 {

	public static void main(String[] args) {
		
		List<String> cities = Arrays.asList("Bangalore", "Mumbai", "Hyderbad", "Ahemdabad", "Musore", "Chennai", "kolkata" 									);
		
		
		
		//Intermediate Operations : It gives another stream Object, we can further chain it and apply some more operation. ex: stream.map(), stream.filter(), stream.sort()
		
		// It takes stream as input and apply processing logic and return another streams.
		
		
//		Note : 'find out' --> filter() method use 
		
				
		List<String> output = cities.stream().filter(word -> word.length() > 7).collect(Collectors.toList());
				
		System.out.println(output);
			

	}

}
