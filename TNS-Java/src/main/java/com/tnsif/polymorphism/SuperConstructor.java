package com.tnsif.polymorphism;
//demo for super constructor

class University{
	String Universityname;
	String location;
	public University(String universityname, String location) {
		super();
		Universityname = universityname;
		this.location = location;
		System.out.println("university constructor executed");
	}
}
class Department extends University{

	String department;

	public Department(String universityname, String location, String department) {
		super(universityname, location);
		this.department = department;
		System.out.println("Department constrtor executed");
	}

	void display() {
		System.out.println("university : "+Universityname);
		System.out.println("location :"+ location);
		System.out.println("Department :"+department);
	}
}

public class SuperConstructor {
public static void main(String[] args) {
	Department d=new Department("VTU ","Belgavi","Cs");
	d.display();
}
}
