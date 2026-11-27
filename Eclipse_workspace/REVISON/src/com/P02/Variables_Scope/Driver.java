package com.P02.Variables_Scope;

/*
 
  Inside Computer Hard-Disk --> We have RAM -->Inside Ram we have 'JRE'  --> Inside JRE --> We have four segments : Code Segment + Static Segment + Heap Segment + Stack Segment.


 #Note : EVery Object has two parts - 
 
 Ex: For 'Dog' Object -
 has part : name, breed, cost (attributes of Dog Object)
 does part : bark, run, bite (methods or actions of Dog object)
 
 Note : In Java, JVM is responsible for creating objects.
 		When we use 'new' keyword inside a method, JVM get activated and ready to create the object as soon as after 'new' keyword we pass the any type of 'constructor' of the class to create a object of the class. 

 
 # Variables : There are many types of variables in Java. We differentiate the variables based on where it is defined -
 
 i) Instance Variable : The variables defined directly inside the class but outside of any types of method, called instance variables.
 Ex :
  
 class Demo{

	int a;   
	float b;
	boolean c;
	double d;

}

 
Instance variables comes under class's 'has' relationship. Coz class has those properties and attributes.

Instance variable occupie space in the HEAP MEMORY during Object creation. If It is default constructor then it assign default values of all instance variables to them with null, 0, 0.0 etc.
Other way, Instance variable automatically initialized with default values of instance variable inside the HEAP memory by JVM. During Object Creation. 

ii) Local variable : -


Local variables are such variables which values will not be initialized by JVM automatically with its default values, We need to explicitly initialize values to it while declaring. Coz Note : The variable which initialized by JVM automatically which created using 'new' keyword get the default values of datatypes; that is instance variables.

 Ex: 
 class Demo{


	public static void main(String[] args){
	
	
		int a = 1;   --> Local variables
		float b = 1.1f;
		boolean c = false;
		double d = 2.2;
	
	}

}



 
 Local Variable : -  The variables defined directly inside the any type of  methods, called Local variables.

Local variables allocate memory in the 'STACK'.
Local variables doest not initialize any default values in the STACK memory, we need to initialize during local variable declaration.





*/

//Another Ex2: : Instance Variable -

class Dog{
	
	String name;
	String breed;
	int cost;
}

class Demo1{
	
	public static void main(String[] args) {
		
//		The object created in java by JVM with only 'new' keyword -
		//Creating object of 'Dog' Class -
		 new Dog(); 
		 
		 /*
		   As soon as we create object using new keyword i.e 'new Dog()'  --> JVM will occupie space in the HEAP Segment of the memory with a address with assigning all instance variable there.
		   
		   
		  */
		 
		Dog d = new Dog();  // d is here a reference Object.
		
	}
}




/*


 
 
 
 
 */

//Example : Local variable -
class Demo2{


	public static void main(String[] args){
	
	
	//	int a;   // --> will get Compile Time error as 
	//	float b;
	//	boolean c;
	//	double d; 
		
		/* 
		  
		 Unresolved compilation problems: - 
		 
		The local variable a may not have been initialized
		The local variable b may not have been initialized
		The local variable c may not have been initialized
		The local variable d may not have been initialized
		 
		 */
		
		// To solve we need to explicitly initialize the value for local variables -
		
		int a = 10;
//		float b = 1.1;  --> Compilation Error coz value '1.1' bydefault treated as double, so to convert it into float we need to put f after the number. 
 		float b = 1.1f;
		boolean c = false;
		double d = 1.1;
		
		System.out.println(a);
		System.out.println(b);
		System.out.println(c);
		System.out.println(d);
	
	}



}