package com.comparable;

import java.util.TreeSet;

public class Test {

	
	
	
	
	public static void main(String[] args) {
		
		Student s1=new Student("bj",1,80.5);
		Student s2=new Student("vj",2,85.0);
		Student s3=new Student("uj",3,83.5);
		
		//NameComparator v= new NameComparator();
		
		 RollNoComparator v=new RollNoComparator();
		
		TreeSet<Student> ts=new TreeSet<Student>(v);
		ts.add(s1);
		ts.add(s2);
		ts.add(s3);
		System.out.println(ts);
		
	}
}
//Comparator interface >> available in java.util package
//it is used to sort class objects on multiple sorting logics.
//it helps to define multiple(custom) sorting orders for a class objects.
//it is useful where external sorting logic is required.