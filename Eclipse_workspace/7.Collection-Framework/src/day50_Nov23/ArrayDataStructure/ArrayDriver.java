package day50_Nov23.ArrayDataStructure;
/*
 
 #1) Array : Array is a Data Structure which stores a collection of similar type of Data or Homogenous Items.
 
 		   Memory Allocation For Array in HEAP AREA is 'contiguous in nature' means as It seats next to each other as per datatype stores. e.g : For integer data each intger dates 4bytes space so if first element at 101 location, then next would be at contiguous i.e 105 and next would be at 109 address.
 		   
 		   Actually Memory Address are HexaDecimal values not 101 or 105.
 		   
 		   Array have 0 based indexing.
 
 
 [10][23][45][45]
 ["Prakash"]["Rahul"]["Shravya"]
 
 
 #2) Representation of an Array :-
 
 int[] ages;  or int ages[];  --> We declared Array for storing integer datatypes.
 String[] names;  or,  String names[];  --> We declared Array for storing String datatypes.
 
 Here, [] can be put with Datatype or Variable, It just repsrents we are stroing the Array Item.
 ages[] --> It is not a normal variable, It is an Array Variable repsrentation.
 
 
 
 #3) To Define the Array :-
 
 a) using new keyword and Fixed size Array -
 
 ages = new int[10]; // using new keyword with fixed array size.
 names = new String[5]; 
 
 It is use when we dont know the intial values of Array, we can define array with some fixed size.
 
 
 
 b) using Array Literals using curly braces when we know know the initial Array items -
 
 int ages[] = {4, 5, 6}; //  Note : Here, We canot declare then assign array values, While Declaration Array values must be assigned.
 String names[] = {"PRajash", "Dev"}; 
 
 It is use When we know the elements of an array.
 
 
 
 
 #4) Memory Allocation for Array In HEAP MEMory : -
 
 int age = 5; ---> an Integer variable takes 4 bytes of memory to allocates the space in Stack AREA.
 
 int[] age = new int[3];  --> It will take 3 * 4 bytes = 12 bytes space in HEAP memory space.
 
 
 Note :-
 
 Stack Memory : It stores Primittive variables, Reference variables, Function Calls.
 HEAP memory : It simply store the object, which may create using new keyword or Any objects. 
 
 
  Example :-
 
 int[] price;   --> price is a reference variable Here which stores in the Stack Memory and Refererence variable stores the memory address of Object created in HEAP memory.
 price = new int[]; // The object created in HEAP Memory and get its memory address.
 
 Note : Actual object get stores in HEAP Memory and reference variable stores in STACK Memory.
 Reference variables --> It points to some memory address allocated in the HEAP AREA.
 
 
 
 #5) Adding elements in Array which created using new keyword and accessing it :-
 
  We can add elements to Array by referencing their index (starting at 0).
 Array is 0th indexing.
 
 
 Note :  What if We try add elements more than its size i.e -
 
		weights[3] = 45; OR,
		weights[-2] = 4; 
		
		We will get "Array Index out of Bounds Exception"
 
 Note : If we try to add elements in Array Literal defined array : also throws "Array Index out of Bounds Exception". coz once we define the Array with initial values, size get fixed to that capacity.
 
 
 #6) Multiple Dimensional or 2D Array or More Dimention : -
 
 Multiple Dimensional or 2D Array is also called as 'Array of Arrays'.
 
 [{}][{}][{}][{}]
 
 In 2D Array, at each Item Index one more array is stored -
 
 0th index --> {1, 2, 3 }
 1th index --> {4, 5, 6 }
 2th index --> {7, 8, 9 }
 
 
 
 #7) Decalring and Represenatation of 2D Array and Assigning it -:-
 
 a) using new Keyword -
 
 int[][] ages = new int[2][3]; 
 
 Here, 2 Represents --> Array have 2 elements and 3 Represents ---> Each elements have 3 items.
 Here, Total elements would be = 2 * 3 = 6 and Space Consumes in Heap Memory is 24 bytes.
 
 Note : [][] --> Represents 'Array of Arrays'.
 
 b) using Array Literal -
 
 int[][] ages = { {1, 2, 3}  ,  {4, 5, 6}  };
 
 Here, Array have 2 elements and Each elements have 3 items.
 
 
 # To access 2D Array -
 
 ages[0]  --> gives array itself i.e first element from array.
 
 ages[0][0]  --> gives first element, first item.
 ages[0][1]  --> gives first element, second item.
 ages[0][2]  --> gives first element, third item.
 
 
 
 
 #8). 3D or More dimentional Array : -
 
 int[][][] ages = new int[2][3][4]; 
 
 Here, total elements would be = 2 * 3 * 4 = 24 elements 
       total space occupies = 24 * 4 = 24 * 4 bytes = 96 bytes total space occipes in the STACK memory.
       
       
       
To access 3D array or update it - 
ages[0][0][0] = 1; 
 
 
 
 #9) To know the array length or size or capacity : Array have inbuilt .length property, By which we can easily get the required length of the array -


int ages[] = {4, 5, 6, 7};

System.out.println(ages.length); // 4


#10) Reading or Accessing Element In array : O(1) constant time complexity. coz we know the indexing and directly can access the element with its index.



#11) Traversing Through the Array : -

We can use loops to traverse through the array. There are many ways to
iterate over the array. The most common ways of looping through arrays
in Java are:

	For Loop
    For each loop
    While loop


VISIT College Wallah Lecture 14 and 15 to complete Array1 and Array2 Complete.





 
 
 Note :- Primitive Data Types Bytes Memory allocation in Stack Memory -

	Data Type	Size in Bytes	
	byte	  1 byte	
	short	  2 bytes	
	int	      4 bytes	
	long	  8 bytes	
	float	  4 bytes	
	double	  8 bytes	
	char	  2 bytes	
	boolean	 ~1 byte*
	
	String x = "Ram"; how many bytes in memory total ?



 
 
 */

public class ArrayDriver {

	public static void main(String[] args) {
		
		
		//i. Array Declaration using Array fixed Size or new keyword -
		int ages[];
//		int[] ages; //OR,
		
		ages = new int[5]; //Creating or allocation the memory space for this Array Object in HEAP memory.
		
		ages[0] = 23;
		
		System.out.println(ages[0]);
		
		
		//ii. Array Declaration using Array Literal or when we know array elements before -
		
		String names[] = {"Prakash", "Shruti"}; // Here, We canot declare then assign array values, While Declaration Array values must be assigned.
		
		System.out.println(names[0]);
		System.out.println(names[1]);
		
		//If i try to add more elements to Array Literals : In case of Array literals, once we define the Array size get fixed.
//		names[2] = "Shravya"; // Will throw 'ArrayIndexOutOfBoundsException'

		
		// iii. Array Items Adds and Accessing it : We can add elements to Array by referencing their index (starting at 0) -
		
		float[] weights = new float[3];
		// Initially, It will have [0.0, 0.0, 0.0]. 

		
		//Adding Items in Array -
		weights[0] = 48; // It will result in 48.0
		weights[1] = 34.5f; // 34.5 
		weights[2] = 23; // If we do not mention decimal to float values it result in 23.0.
 		
		System.out.println(weights[0]);
		System.out.println(weights[1]);
		System.out.println(weights[2]);
		
		System.out.println(weights.length); // To know the array size, we use .length attribute or property.
		
		
		//Note : What if We try add elements more than its size -
//		weights[3] = 45; // We will get "Array Index out of Bounds Exception"
	
//		System.out.println(weights[-1]); // this also Throws "Array Index out of Bounds Exception".
		
		
		//iv. MultiDimentional or 2D Array : -
		
		
		int[][] price = {  {1, 2, 3}  , {4, 5, 6} }  ;
		
//		price[0] -->  gives array itself i.e first element from array.
		
		System.out.println(price[0]); //  array itself i.e {1, 2, 3} // It will print the object.
		
		System.out.println(price[0][0]); // 1
		System.out.println(price[0][1]); // 2
		System.out.println(price[0][2]); // 3
		
		System.out.println(price[1][2]); // 6 --> last item from 2nd element. 
		
//		OR, 
		
		int[][] price1 = new int[2][3]; 
		//Initially, It will have [[0, 0, 0], [0, 0, 0]]. 
		
		//To add elements here -
		
		//First element adding three items -
		price1[0][0] = 1; 
		price1[0][1] = 2; 
		price1[0][2] = 3; 
		
		//Second element adding two items -
		price1[1][0] = 4;
		price1[1][1] = 5;
		
//		It wil appear like this internally : { {1, 2, 3} , {4, 5, 0} }
		
		System.out.println(price1); // It will print the object.
		
	}

}





/* 


Array : It is a Container --> hold or store similar type (int, Boolean, Employee, Account, String,
Delivery, Invoice, Notification, User etc ... ) of data.

Arrays are used to store multiple values in a single variable, instead of declaring separate variables for each value.


Array use contiguous memory location to store array data.
Array is fixed in size. Means Once you create an array, it can not be changed later.



Why to use to Array -

Easy to use(access)
Organized with same type
Index based
[][][][][]
0 1  2 3 4


Array Limitation - 
Fixed in size : We cannot change size dynamically or run-time once we define array size.




# To create an Array In Java : There are two ways -

a) Creating an Empty array with array size and assigning array element later : It is use to create empty array with fixed number of elements, which you can fill later -

Syntax : To declare an array, define the datatype with square brackets[ ] or define the variable with square bracket either one  and then followed by new keyword and then define Datatype with its size -

Datatype[] <arr_name> = new  Datatype[5];  //size is 5 

OR,

Datatype <arr_name>[] = new  Datatype[5];  --> Assign array value later.


Here, Once we create the array of suppose size 5 and we do not assign its element, then default value get assigns accoriding to its datatype.


b) Creating Array with directly assigning it values : When we already know the values we use this way to create the array and when we dont know the array element we use 'new' keyword to create array and assign its value later.


Syntax : Declare with datatype with [] and then assign array values using curly braces{}.

Datatype[] <arr_name> = {"Item1", "Item2"};

OR,

Datatype <arr_name>[] = {"Item1", "Item2"};








*/


