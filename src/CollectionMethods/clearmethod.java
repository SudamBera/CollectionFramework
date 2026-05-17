package CollectionMethods;

 import java.util.ArrayList;

public class clearmethod {
	
	public static void main(String[] args) {
		
		
		ArrayList al = new ArrayList();
		
		 al.add(10);
		 al.add("hello");
		 al.add(true);
		 al.add(3.14f);
		 
		 System.out.println(al);
		 
		 System.out.println(al.isEmpty());
		 
		 al.clear();
		 System.out.println(al);
		 
		 System.out.println(al.isEmpty());
	}

}
