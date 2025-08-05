package JavaCollectionsSet;

import java.util.HashSet;
import java.util.Set;

public class HashSet1 {
	
	public static void main(String[] args) {
		
		Set<String> set = new HashSet<>();
		set.add("Java");
		set.add("Spring");
		set.add("boot");
		set.add("Java");
		
		System.out.println("HashSet :" + set);
	}

}
