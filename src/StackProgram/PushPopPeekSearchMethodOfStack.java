package StackProgram;

import java.util.Stack;
import java.util.Vector;

public class PushPopPeekSearchMethodOfStack {

	public static void main(String[] args) {
     Stack sk = new Stack(); 
     
     Vector v;
        sk.add(20);
		sk.add("Hello");
		sk.add(true);
		sk.push(3.14f);
		sk.add(40);
		sk.add(20);
		sk.push(90);
		System.out.println(sk);
        Object e = sk.search(20);
       System.out.println(e);

		System.out.println(sk);
	}

}
