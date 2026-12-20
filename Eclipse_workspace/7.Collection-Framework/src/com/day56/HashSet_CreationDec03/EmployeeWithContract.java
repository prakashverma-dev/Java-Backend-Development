package com.day56.HashSet_CreationDec03;

import java.util.HashSet;
import java.util.Set;



//Note : Whenever we add any custom Object to the HashSet or 'Hashing' Based Collection, We need to make sure .equals() and hashCode() methods must be overridden ie we are not breaking 'hashing based Colletion' which completely depends on hashCode() and equals() method, so in order to maintain the contract between them. 


//Note : FOr String Object, java already ovverridden the .equals() and hashCode() methods.

public class EmployeeWithContract {

	String name;

	public EmployeeWithContract(String name) {
		
		super();
		this.name = name;
	}
	
//	 Note : Since, Ideally Both Content 'Rakeeb' and 'Rakeeb' is same so we need to make sure it is meaningfully same or equal in order to follow the contract between .equals and hashCode. It is done by overriding the parent Object Class's equal method in our custom Employee Class -
	@Override
	public boolean equals(Object obj) {
		
		// will write my custom logic with passing 'obj' 
		EmployeeWithContract e = (EmployeeWithContract) obj; // Object obj = new Employee();
		//Here, 'obj' is more specific Employee type for this class; if we passed as 'Employee' type we didnt had to downcast above.
		
//		Boolean result = e.name.equals(this.name); //Here,  this.name --> It is passed object with its variable 'name' compare with current e.name;  	
//		return result; // returns boolean
		
		
//		return (this == obj); // Rather checking the direct Object with its reference, we will check the data i.e content
		return (this.name == e.name);
		
	}
	
	
	//Overridding the Hashcode for same 'name' content accross all the Objects created from this class - 
	@Override // annotation to ensure all rules are checks while writing the code 
	public int hashCode() {
		
		int hash = this.name.hashCode();
		return hash;
	}
	
}

class Driver3{
	
	public static void main(String[] args) {
		
		EmployeeWithContract e1 = new EmployeeWithContract("Rakeeb");
		EmployeeWithContract e2 = new EmployeeWithContract("Rakeeb");
		
		System.out.println("Meaningfully Check : "+ e1.equals(e2)); // true --> as we have overridden the .equals() method in our custom class to check the content of the Object rather the reference.  --> Hence, e1 and e2 Objects are meaningfully same. 
		
		// As We made the above two Objects meaningfully same so..so As per condition-1 if two Objects content or meaningfully Same then their Hash Code  must be same -
		System.out.println("HashCode Check : "+ e1.hashCode()+ " , "+e2.hashCode()); // 2060468723 , 622488023 --> Different so we need to make it same by overridden in custom Class - (Here .hashCode() calls from 'Object' Class)
		
		

		Set<EmployeeWithContract> empSet = new HashSet<EmployeeWithContract>();
		
		empSet.add(e1);

		empSet.add(e2);
		
 
		System.out.println(empSet.size()); //2 (Before HashCode Overridden) ---> Still 2 coz both Objects still have different HashCodes 
		
//		Note : for any custom Class, when we are overridden the .equals() method we must override the hashcode() method and vice-versa. Then only the contract between .hashcode() and .equals() will be maintained for that custom Class -
		
		System.out.println(empSet.size()); //1 (After HashCode Overridden) ---> Hence, Now We are able to maintained the contract between both hashCode() method and .equals() method.
		
		
	}
	
}
