package JavaCollectionsList;

import java.util.Vector;

public class vector {
	
	public static void main(String[] args) {
		
		Vector<Double> vec = new Vector<>();
		vec.add(150.3);
		vec.add(162.22);
		vec.add(699.32);
		
		System.out.println("Vector List :" + vec);
		
		vec.set(2, 122.8);
		
		System.out.println("After alter VectorList :" + vec);
		
		vec.remove(2);
		System.out.println("After removal vectorList :" + vec);
	}

}