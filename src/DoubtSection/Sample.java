package DoubtSection;

import java.util.TreeSet;

public class Sample implements Comparable {

	 private String name;
	int rollnumber;
	float marks;
	float height;

	public Sample(String name, int rollnumber, float marks, float height) {
		this.setName(name);
		this.rollnumber = rollnumber;
		this.marks = marks;
		this.height = height;
	}

	@Override
	public int compareTo(Object o) {
		Sample s = (Sample) o;

		if (this.marks < s.marks) {
			return 76;
		} else if (this.marks > s.marks) {
			return -72;

		} else {
			return 0;
		}

	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

}
