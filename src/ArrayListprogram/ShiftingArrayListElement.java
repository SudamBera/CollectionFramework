package ArrayListprogram;

import java.util.ArrayList;

public class ShiftingArrayListElement {

	public static void main(String[] args) {
		ArrayList al = new ArrayList();

		al.add(10);
		al.add("Hello");
		al.add(true);
		al.add(3.13f);
		al.add(65);
		al.add(null);

		System.out.println(al);

		System.out.println("before" + al.indexOf(65));

		al.add(4, 70);
		System.out.println("after" + al.indexOf(65));
  
		System.out.println(al);
	}
}
