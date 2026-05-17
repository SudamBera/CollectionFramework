package com.listmethod;

import java.util.ArrayList;
import java.util.List;
import java.util.Stack;

public class GetMethod {

	
	public static void main(String[] args) {
		
		Stack b;
		
		 List c;
		 ArrayList al = new ArrayList(10);
		 
		  al.add(10);
		  al.add(null);
		  al.add(11);
		  al.add(13);
		  al.add("hello");
		  al.add(13);
		  al.add(1);
		  al.add(13);
		  
		 System.out.println(al.subList(1, 4));
		  
	}
}
