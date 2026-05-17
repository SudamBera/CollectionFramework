package collectionframeworkallprogram;

import java.util.ArrayList;

public class howToCreatAnCollection {

	public static void main(String[] args) {

		ArrayList al = new ArrayList();

		al.add(10);

		al.add(20);

		al.add("Hello");

		al.add(true);

		al.add(12);
		al.add(15);
		al.add(20);
		al.add(30);

		al.remove(3);

		System.out.println(al);
	}
}
