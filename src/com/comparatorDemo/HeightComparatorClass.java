package com.comparatorDemo;

import java.util.Comparator;

public class HeightComparatorClass  implements Comparator {

	@Override
	public int compare(Object o1, Object o2) {
		
		Student s1 = (Student)o1;
		Student s2 = (Student)o2;
		
		if(s1.height<s2.height) {
			
			return -72;
		}else if (s1.height>s2.height) {
			
			 return 89;
		}else
				return 0;
	}

}
