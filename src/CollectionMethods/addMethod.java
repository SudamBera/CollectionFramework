package CollectionMethods;

import java.util.Collection;
import java.util.ArrayList;

public class addMethod {
	public static void main(String[] args) {

		Collection c;

		ArrayList al = new ArrayList();

		al.add(10);
		al.add(20);
		al.add("Hello");
		al.add(3.14f);
		al.add(true);
		al.add(25);

		
		
		System.out.println(al.add(4.56f));
		
		System.out.println(al);
		
		

	}

}
