package markerclassexample;


@Singleton
public class Parent{

	private static final Parent p = new Parent();
	
	private Parent(){
		
			
	}
	
	public Parent getInstance() {
		return p;
		
	}
}
