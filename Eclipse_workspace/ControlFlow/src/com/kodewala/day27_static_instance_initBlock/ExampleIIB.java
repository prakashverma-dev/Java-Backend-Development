package com.kodewala.day27_static_instance_initBlock;

import java.util.Iterator;

//  * how many active users are currently available or LIVE watching on hotstar application  ---> use case of IIB - 
// Count the no of object created === active user in the system 
class HotStarUser{
	
	String userId;
	String userName;
	String userType;
	public static int liveUserCount = 0;
	
	
	//Paid User Constructor for creating Object -
	public HotStarUser(String userId, String userName, String userType) {
		super();
		this.userId = userId;
		this.userName = userName;
		this.userType = userType;
	}

	
	//Free User Constructor for creating Object -
	public HotStarUser(String userName, String userType) {
		super();
		this.userName = userName;
		this.userType = userType;
	}
	
	//Default Constructor -
	public HotStarUser() {

	}
	
	
	//This IIB block will be called by all three constructor, one at a time whatever conrtuctor get used in creating the object -
	
	//Instance init Block to count the total no of Object created from this class -
	{
		
		liveUserCount = liveUserCount + 1; // As for each object creation this block will execute each time of this class after the super() method.
	}
	
	

	
}



//Driver class to allow to loggin the users to its creates the object as soon as user logged in -
class UserLoggedInUI {
	

	public static void main(String[] args) {
		
//		Note : When we logged in to YONO Bank Account, system start showing you active coz there is object get created with your data inside SBI system.
		
		//Similarly, As soon as We create the Object for either Free User or Paid User, It counts as Active User in the system as Object created for them -
		
		HotStarUser user1 = new HotStarUser("guest", "Free"); // userName is Guest, and userType is Free and userID is valid for free user.
		HotStarUser user2 = new HotStarUser("guest", "Free");
		HotStarUser user3 = new HotStarUser("guest", "Free");
		HotStarUser user6 = new HotStarUser("guest", "Free");
		
		//Paid Users -
		HotStarUser user4 = new HotStarUser("PRA12332", "Prakash Verma", "Paid");
		HotStarUser user5 = new HotStarUser("JK34343", "Priyanshu Singh", "Paid");
		HotStarUser user7 = new HotStarUser("JK34343", "Priyanshu Singh", "Paid");
		
		//Let's check the total no of Object created ====> active user -
		System.out.println("Total Live Users are :"+ HotStarUser.liveUserCount); //static field or static method directly call with its Class name outside of own class or in same class. 
		


		
//		Note :  In Realtime, We dont create object like above manually, Actually we sent request to login on UI page, as soon as user logged in object created HotStar System. Like 100 User logged in to system -
		
		for (int i = 0; i < 1000 ; i++) { // 1000 users are using our application like zepto
			
			HotStarUser user = new HotStarUser("guest", "Free"); //100 user loggined i,e 1000 times object created.
			
		}
		
		System.out.println("Total Live Users are :"+ HotStarUser.liveUserCount);  //updated LIVE USERS

//Note : We should have user updating part of 'liveUserCount' in each constrictor we defined but we dont coz it will repeat same code and one more thing constructor is not meant for business logic, It is meant for only 'Initlialize the state of the object' i.e intilialize the clsss attributes to the object. 
		
		//Business logic is alwsy parts of methods or initlialization blocks.

	}

}
