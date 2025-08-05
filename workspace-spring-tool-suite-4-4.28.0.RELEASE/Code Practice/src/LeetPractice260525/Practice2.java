package LeetPractice260525;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class Practice2 {
	public static void main(String[] args) {
		List<String> input = Arrays.asList("apple", "banana", "kiwi", "apple", "cherry", "blueberry", "avocado", "pear", "banana");
		List<String> result = input.stream()
				.distinct() //"apple","banana","kiwi","cherry","blueberry","avocado","pear"
				.sorted(Comparator.comparingInt(String::length).reversed() // length by ascending to descending --> "blueberry","avocado",banana","cherry",apple","kiwi","pear"
						.thenComparing(Comparator.naturalOrder()) // 
						).limit(5) //
				.collect(Collectors.toList()); //blueberry","avocado",banana","cherry",apple"
		System.out.println(result);
	}

}
