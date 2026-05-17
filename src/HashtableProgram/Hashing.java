package HashtableProgram;

import java.util.Hashtable;
public class Hashing {
	 public static void main(String[] args) {
		
	Hashtable ht = new Hashtable();
	ht.put(17, "A");
	ht.put(11, "B");
	ht.put(9, "C");
	ht.put(14, "D");
	ht.put(14, "Y");
	ht.put(17, "B");
	System.out.println(ht);
	}

}
