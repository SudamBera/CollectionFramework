package com.comparabledemo;

import java.util.TreeSet;

public class Test {

	public static void main(String[] args) {
		
		
		 TreeSet ts = new TreeSet();
		 
		Student Pratik = new Student("pratik",   21,   72.5f,  5.6f);
		Student jyoti = new Student("jyoti",     56,   85.2f,  5.2f);
		Student Deepika = new Student("Deepika", 12,   76.5f,  5.4f);
		Student Rohan = new Student("Rohan",     43,   91.5f,  5.7f);
		Student Mohini = new Student("Mohini",   19,   91.9f,  5.3f);
		Student Tushar = new Student("Tushar",   102,  78.5f,  5.9f);
		
		ts.add(Pratik);
		
		ts.add(jyoti);
		ts.add(Deepika);
		
		ts.add(Rohan);
		ts.add(Mohini);
		ts.add(Tushar);
		
		System.out.println(ts);
	}
	
}
