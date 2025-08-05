package LeetPractice260525;

import java.util.Set;

public class Interview {
	public static void main(String[] args) {
		String name = "prakash";
		int size = 2;
		Long count = getVowelsCount(name,size);
		System.out.println("Count of Vowels : "+ count );
		
	}

	private static Long getVowelsCount(String name, int size) {
		Set<Character> set = Set.of('a','e','i','o','u');
		return name.chars().mapToObj(ch -> (char) ch).filter(ch -> set.contains(ch)).map(ch -> ch.toString()).count();
	}

}
