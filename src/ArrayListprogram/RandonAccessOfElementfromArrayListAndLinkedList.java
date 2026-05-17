package ArrayListprogram;

import java.util.ArrayList;

import java.util.LinkedList;
import java.util.List;

public class RandonAccessOfElementfromArrayListAndLinkedList {

	public static void main(String[] args) {

		 ArrayList al =new ArrayList();
		 
		  List c;

		//LinkedList al = new LinkedList();

		al.add(20);
		al.add("Hello");
		al.add(3.14f);
		al.add(true);
		al.add(50);
		al.add(45);
		al.add(25);

		System.out.println(al.get(5));
	}
}
