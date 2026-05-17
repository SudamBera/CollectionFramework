package CollectionMethods;

 import java.util.ArrayList;

public class containsAllMethod {
	
	public static void main(String[] args) {
		 int [] x = {19,34,67,89, 101,102};
		 
		 int [] y  = {12,67,89,19,34,25,60};
		 
		  ArrayList ax =new ArrayList();
		  
		  ArrayList ay =new ArrayList();
		  
		 
		 for(int ele :x) {
			 
			 ax.add(ele);
			 }
		 for(int ele :y) {
			 
			 ay.add(ele);
		 } 
			 
		 
		 boolean n=ax.addAll(ay);
			 
			 System.out.println(n);
			 
			 System.out.println(ax);
			 
		 
		
		 }
	}


