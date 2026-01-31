package com.comparable;

public class Student{ // implements Comparable >> to sort class on single logic,it is functional interface, contains only single method

	
	String name;
	int rollNo;
	double marks;
	public Student(String name, int rollNo, double marks) {
		super();
		this.name = name;
		this.rollNo = rollNo;
		this.marks = marks;
	}
	
	
	
	
	
	
	
	@Override
	public String toString() {
		return "Student [name=" + name + ", rollNo=" + rollNo + ", marks=" + marks + "]";
	}
	

	
}
//Comparable >> available in java.lang package
//it is used when a class needs its objects to be comparable.class must implement this interface.
//used to sort class on single logic.
//it is functional interface,contains only single method.
//it is used to sort class objects in natural sorting order.
//it it used when we want to write sorting logic itself in class.
//due to this class has limitation it can be sorted on single logic.
//