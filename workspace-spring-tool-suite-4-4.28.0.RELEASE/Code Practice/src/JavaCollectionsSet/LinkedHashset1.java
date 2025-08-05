package JavaCollectionsSet;

import java.util.LinkedHashSet;
import java.util.Set;

public class LinkedHashset1 {
	
	public static void main(String[] args) {
		Set<String>linkSet = new LinkedHashSet<>();
		linkSet.add("Java");
		linkSet.add("Spring");
		linkSet.add("Java");
		linkSet.add("Boot");
		
		System.out.println("LinkedHashSet :" + linkSet);
	}

}
