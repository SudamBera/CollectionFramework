package DoubtSection;

import java.util.TreeSet;

public class Test {

	public static void main(String[] args) {

		Sample ritik = new Sample("ritik", 7, 65.7f, 69.4f);
		Sample sagar = new Sample("sagar", 3, 61.7f, 67.4f);
		Sample rohan = new Sample("rohan", 4, 68.7f, 89.4f);
		Sample sajan = new Sample("sajan", 10, 85.7f, 98.4f);

		TreeSet ts = new TreeSet();

		ts.add(ritik);
		ts.add(sagar);
		ts.add(rohan);
		ts.add(sajan);

		
		  for (Object  p: ts) {
			
			  System.out.println(((Sample)p).getName());
		}

	}

}
