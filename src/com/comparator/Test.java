package com.comparator;

import java.util.TreeSet;

import DoubtSection.Sample;

public class Test {

	public static void main(String[] args) {

		Sample1 ritik = new Sample("ritik", 7, 65.7f, 69.4f);
		Sample1 sagar = new Sample("sagar", 3, 61.7f, 67.4f);
		Sample1 rohan = new Sample("rohan", 4, 68.7f, 89.4f);
		Sample1 sajan = new Sample("sajan", 10, 85.7f, 98.4f);

		TreeSet ts = new TreeSet();

		ts.add(ritik);
		ts.add(sagar);
		ts.add(rohan);
		ts.add(sajan);

		for (Object p : ts) {

			System.out.println(((Sample)p).getName());
		}

	}
}
