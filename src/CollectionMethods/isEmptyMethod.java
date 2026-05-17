package CollectionMethods;

import java.util.ArrayList;

public class isEmptyMethod {

	public static void main(String[] args) {

		ArrayList al = new ArrayList();

		al.add(10);

		al.add(0);

		al.add("hello");

		al.add(3.14);
		
		 System.out.println(al.isEmpty());
	}
}
