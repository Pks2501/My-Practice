package AdvancedJava;

import java.util.Map;
import java.util.stream.Collectors;

public class Sample {
	
	public static void main(String[] args) {
		String name = "Prakash";
		Map<Character,Long> charCounts = getCharCounts(name);
		System.out.println("Character Counts :"  + charCounts);
				
	}

	private static Map<Character, Long> getCharCounts(String name) {
		return name.chars().mapToObj(ch -> (char) ch).map(ch -> Character.toLowerCase(ch)).collect(Collectors.groupingBy(ch -> ch,Collectors.counting()));
		
	}

}
