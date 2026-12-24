package com.day69.StreamAPI2_Dec23;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

/*
 
 In Java, Stream.map() is an intermediate operation in the Java 8+ Streams API that transforms each element of a stream into another object or value using a given function.
(Note: If you meant the java.util.Map data structure for storing key-value pairs, see the note at the bottom).

How Stream.map() Works

• Purpose. It takes a Function (usually a lambda expression or method reference), applies it to every element in the stream, and returns a new stream containing the transformed results.
• Non-Mutating. It does not change the original list or collection; it produces a brand-new stream.
• Lazy Execution. Because it is an intermediate operation, map() does not run until a terminal operation (like .toList(), .collect(), or .forEach() , count()  ) is called at the end of the pipeline.

# Lazy Operation : All Intermidate Operation is only I will execute when the terminal operation get called at any where in the pipeline, called Lazy Operation.

Intermidiate Operarion are Lazy Operation.
 
 
 //Task3 : Find our even number from given list of integers and then multiply by 5. 
 // Also you can count the number as well or total.

//INput : list of Integers(10K)
//Operation : Find out --> filter(logic : num % 2 == 0) --> stream --> map(logic) --> stream --> count/collect --> result.

 
 
 Q. What will be happen if you call terminal Operation Twice ? // When we get 'Illegal State Exception' in STREAM API ?
 
 Answer : As In first go, stream Object when we performed the terminal operation, Stream Object get closed. and again If I try to do on same stream Object another termainal operation or any intermidiate operation it will throw an Exceptions. 
 
 
 Once stream is closed, we can not call it twice. In pArticular pipeline only once terminal operation happen.
 
 
 */
public class Driver {

	public static void main(String[] args) {
		
		List<Integer> nums = Arrays.asList(0,1,6,7,8,6, 13, 12);
		
		Stream<Integer> streamObj = nums.stream();
		
		List<Integer> result = streamObj.filter(n-> n % 2 == 0).map(n-> n*5).collect(Collectors.toList());
		
		System.out.println(result);// [0, 30, 40, 30, 60]
		
		// Another Terminal Operation : forEach()
		Stream<Integer> streamObj1 = nums.stream();
		
		streamObj1.filter(n-> n % 2 == 0).map(n-> n*5).forEach(data -> System.out.println(data)); // one value at a time
		
		
		// Another Terminal Operation : count()
		Stream<Integer> streamObj2 = nums.stream();
		
		long count = streamObj2.count();   // streamObj2 is closed now as we called the terminal Operation once here. Further on same streamObj2 we can not perform any intermidate or terminal Operation. If you want to perform the intermidate/terminal Operation, create another streamObject.

		System.out.println(count); // 8
		
		
		// Illegal State Exception Check : When we perform any operation on streamObject which are started being Operated or Closed, It will throw an Exception as 'Illegal State Exception'. Ex: the above streamObj2 is closed now, we try to perform any operation like intermidiate or terminal operation we get the same Exception -
		
		streamObj2.map(n-> n*2); // Illegal State Exception : stream has already been operated upon or closed.
		streamObj2.count(); // Illegal State Exception : stream has already been operated upon or closed

//		Note : When a streamOject either touched as Operated i.e in Intermidiate phase or Applied once the terminated i.e Terminated then we can not use that streamObject again in order to process any Intermidiate Operation or Terminal Operation.
		

	}

}
