package com.P02.Variables_Scope;

/*
 
 
 # Variable Types : -  In Java, variables are categorized in two types based on scope(local, instance, and static variables) and on data type (primitive and reference types) -

 
 
 # Variables Types Based on Scope : Based on where a variable is declared and how it is stored in memory, Java defines three variable types -
 

 
 a) Local Variables : Local Variables are Declared inside any type of method(main, static, etc), constructor, or block.

  -> Local Variables are created when the block is entered and destroyed upon exit (stored in stack memory).
  -> Local Variables must be initialized before use because Java does not assign them default values like instance variables. Hence, Local variables cannot left on declared only, we need to assign value while declaring local variable.
  ->  Scope : Local Variables are accessible Only within that block or method. Means local variable can not accessible outside of its scope or its block.
 		
 	
 Note: Method parameters are also treated as local variables.
 

 
 b) Instance Variables (Non-Static Fields):  Declared inside a class but outside of any type of method, constructor, or block. 
 
 	-> Instance variables are known as non-static variables.
 	->  Instance variables are created when an object is instantiated and destroyed when the object is destroyed (stored in heap memory).
 	-> Instance variable can have access specifiers; default access is used if none is specified. e.g : String name;
 	-> Each object (instance) of the class gets its own independent copy.
    -> Java assigns default values (like 0, false, or null) if uninitialized instance variables.
    -> Scope : Instance Variables are accessible throughout the class except inside static method or via object call.
    -> Instance Variables can be initialized using constructors or instance blocks.
    
  Note : Instance variables are not access directly inside the 'static' method. It need to create object to get accessible.
 
 
 
 
 

 
 c) Static Variables (Belong to Class i.e Class variable ) :  Static Variables are declared inside a class using the static keyword but outside any type of method. 
 
  -> Like Instance Variable, Java assigns default values for Static variables if it is not assigned any value.
  -> Static variable are created when the class loads and persists or destroyed till the program ends.
  -> Static variable can be initialized using static blocks.
  
  -> They are shared among all objects of the class and exist for the entire lifetime of the program. 
  -> There is only one copy of a static variable for the entire class, and all objects share it.
  -> A single copy is shared across all objects.
  -> Scope : Static variables are accessible throughout the class with or without Class name but outside of Class via class name.
 
 

 Static variables belong to class its self. So It can be access directly with its name inside class or with its Class Name.
 To access static variables outside of Class, Acces it via ClassName.<variable>.
 Even Objects created from class, Only a single copy of Static variable exists in memory. 
 After Object created from class, single copy static variable shared across all objects created.


 
 
 ## Variable Types Based on DataType(What Data They Store) :- 
 
 Every variable in Java is statically typed and falls into one of two data type groups.
 
 Every variable in Java must also be declared with a specific data type that dictates what kind of values it can hold.
 
 a) Reference (Non-Primitive) Variables : Store memory address pointing to an object rather than the actual data itself. Examples : String, Arrays, Classes, Interfaces and Custom Type or User-Defined Class.
 
 b) Primitive Variables : Store simple, single value and actual value directly in memory. Java has 8 primitive types -
  byte, short, int, long (whole numbers), float, double (decimals), char (single characters), and boolean (true or false).



# Summary Important Variable Types :- What are all types of variable Present in Java : -
 
 i. Instance variables (belong to all Object)
 ii. Static Variables (belongs to class itself and same variable shared across all Objects)
 iii. Local variables (belongs to method or any blocks or method Parameters)
 iv. Reference variable (stores the memory address of an Object)
 v. Primitive Variable (stores the actual value )
  
 
 
 
 
 

 
 
 
 
 
 
 
 */

// Example -  
class Demo{
	
   static String name = "Prakash" ;
   
   String age;
   int rollNo;
	
	
	
	public static void main(String[] args) {
		
		System.out.println("Demo.main()...START");
		
		//Accessing static variable -
		System.out.println(name);
		System.out.println(Demo.name); //It is needed when accessing static variable or method outside of the class.
		
		// Instance variables are not access direclty inside the 'static' method. IT need to create object to get accessible.
		Demo dm = new Demo();
		System.out.println(dm.age);
		System.out.println(dm.rollNo);
	
		
		System.out.println("Demo.main()...END");
	}
	
	//Instance method or non-static method -
	void check() {
		
		//Accessing the instance variable inside non-static method  -
		System.out.println(age);
		System.out.println(rollNo);
		
		// Accessing static variable -
		System.out.println(name);
		System.out.println(Demo.name);
	}
	
	
	
}




public class Driver01_VariableTypes {
	
	public static void main(String[] args) {
		
		//To access static variable outside of its own class, we can call it using its class name without creating object -
		System.out.println(Demo.name);
		
		//To access the instance variable of the 'Demo' Class need to create object of Demo Class -
		new Demo(); // created one object of 'Demo' Class in HEAP with 'xyz123' memory address.
		
		Demo demo1	= new Demo(); //Now, created one 'reference variable' demo1 in stack which stored the memory address of object created i.e demo1 stores the address of object in stack i.e 'xyz123'.
		Demo demo2 = new Demo();
		
		System.out.println(demo1.name);
		System.out.println(demo2.name);
		
		
		
	}

}

//Another Example -
class Employee {
	
	   //1. Instance variable (unique to each Employee object)
	   String employeeName; 

	   //2. Static variable (shared across all Employee objects)
	   static String companyName = "TechCorp"; 

	   public void calculateBonus(int baseSalary) { //3. 'baseSalary' is a method parameter (local variable)
		   
	       //3. Local variable (exists inside this method)
		   double bonus = baseSalary * 0.10;
		   
	       System.out.println(employeeName + " gets a bonus of " + bonus);
//	       Note : Here instance variable 'employeeName' are accessible inside the instance method only.
	   }
	   
}


