package com.comparable;

import java.util.TreeSet;

public class Test {	
public static void main(String[] args) {
	
	TreeSet ts = new TreeSet();
	
	Student pratik = new Student();
	Student jyoti = new Student();
	
	Student deepika = new Student();
	Student mohini = new Student();
	Student tushar = new Student();
	
	ts.add(pratik);
	ts.add(jyoti);
	ts.add(deepika);
	ts.add(mohini);
	ts.add(tushar);

	System.out.println(ts);
	
}

}
