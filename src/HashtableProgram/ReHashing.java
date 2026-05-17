package HashtableProgram;

import java.util.Hashtable;

public class ReHashing {

	public static void main(String[] args) {

		Hashtable ht = new Hashtable();

		ht.put(17, "A");
		ht.put(11, "B");
		ht.put(9, "C");
		ht.put(14, "D");
		ht.put(3, "E");
		ht.put(7, "F");
		ht.put(19, "G");
		ht.put(16, "H");
		ht.put(32, "I");

		System.out.println(ht);
	}
}
