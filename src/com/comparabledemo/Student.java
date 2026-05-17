package com.comparabledemo;

import java.util.TreeSet;

public class Student implements Comparable<Student> {
	private String name;
	private int rollnumber;
	private float marks;
 	private float height;
	public Student(String name, int rollnumber, float marks, float height) {
		this.name = name;
		this.rollnumber = rollnumber;
		this.marks = marks;
		this.height = height;

	}
	@Override
	public int compareTo(Student s2) {
		
		if(this.marks<s2.marks)
			return 22;
		else if(this.marks>s2.marks)
			return -45;
		else
		
		return 0;
	}
	
	@Override
	public String toString() {
		
		return this.name;
	}

}
