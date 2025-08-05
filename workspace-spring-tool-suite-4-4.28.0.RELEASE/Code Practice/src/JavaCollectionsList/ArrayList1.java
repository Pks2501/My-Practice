package JavaCollectionsList;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

public class ArrayList1 {
	public static void main(String[] args) {
		List<Integer> numbers = new ArrayList<>(Arrays.asList(10,20,40,70,60));
		
		for(Integer num : numbers) {
			System.out.println(num + " ");
		}
		System.out.println();
		
		Iterator<Integer> it = numbers.iterator();
		while(it.hasNext()) {
			System.out.println(it.next());
			
		}
		
		System.out.println();
	}
	
	
	
	


}
