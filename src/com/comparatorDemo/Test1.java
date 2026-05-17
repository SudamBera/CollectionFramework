package com.comparatorDemo;

import java.util.TreeSet;

public class Test1 {

	public static void main(String[] args) {

		Student ritik = new Student(12, "ritik", 67.4f, 6.2f);
		Student rohan = new Student(10, "rohan", 77.4f, 5.2f);
		Student suhas = new Student(15, "suhas", 57.4f, 6.4f);
		Student kiran = new Student(11, "kiran", 97.4f, 5.6f);

		TreeSet ts = new TreeSet( new MarksComparatorDemo());

		ts.add(ritik);
		ts.add(rohan);
		ts.add(suhas);
		ts.add(kiran);

		for (Object s : ts) {

			System.out.println(((Student) s).name);
		}
	}
}
