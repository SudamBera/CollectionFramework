package com.comparator;

import java.util.Comparator;

public class heightComparator  implements Comparator{

	@Override
	public int compare(Object o1, Object o2) {
		
		Sample1 s1 =(Sample1)o1;
		
		Sample1 s2= (Sample1)o2;
		
		 if(s1.height< s2.height) {
			 
			 return -72;
		 }else if (s1.height> s2.height) {
			 
			 return 98;
		 }else 
		
		return 0;
	}

	
	
}
