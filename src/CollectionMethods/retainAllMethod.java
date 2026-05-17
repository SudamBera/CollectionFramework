package CollectionMethods;

import java.util.ArrayList;

public class retainAllMethod {
	public static void main(String[] args) {
		int[] x = { 19, 34, 40, 60, 90 };

		int[] y = { 12, 67, 89, 19, 34, 25, 60 };

		ArrayList ax = new ArrayList();

		ArrayList ay = new ArrayList();

		for (int ele : x) {

			ax.add(ele);
		}
		for (int ele : y) {

			ay.add(ele);
		}

		ay.retainAll(ax);
		System.out.println(ax);
		System.out.println(ay);

	}
}
