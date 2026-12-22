package com.day53.LinkedList_Implementation;



public class Driver {

	public static void main(String[] args) {
		
		LinkedList nums = new LinkedList(); // with No Type
		
		nums.add(5); //To Insert an value, it creates own node reference as well
		nums.add(9); 



		
//		nums.addFirst(12); // will add to first position directly
//		System.out.println(nums.get(2)); // 9 ( it jumps from head to target node, coz LinkedList doesnot have index concept internally)

//		System.out.println(nums.peek()); // 12 (to peek the head node) 
		

		
		System.out.println(nums); // [5, 9]
		
		

	}

}
