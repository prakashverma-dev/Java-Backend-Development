package com.P02.Variables_Scope;


//Example: This example demonstrates that local variables are only accessible within the block in which they are declared -
public class Driver02_LocalVariableExample {

	public static void main(String[] args) {
		
		 // x is a local variable
        int x = 10;

        // message is also a local variable
        String message = "Hello, world!";

        System.out.println("x = " + x);
        System.out.println("message = " + message);

        if (x > 5) {
            // result is a local variable coz it is inside a block
            String result = "x is greater than 5";
            System.out.println(result);
        }
        
        // Uncommenting the line below will result in a compile-time error -
        
//        System.out.println(result); //canot access local variable outside of its scope
        
        
        for (int i = 0; i < 3; i++) {
            String loopMessage
                = "Iteration "
                  + i; // loopMessage is a local variable
            System.out.println(loopMessage);
            
        }
        // Uncommenting the line below will result in a compile-time error -
        
        // System.out.println(loopMessage);

		
		

	}

}
