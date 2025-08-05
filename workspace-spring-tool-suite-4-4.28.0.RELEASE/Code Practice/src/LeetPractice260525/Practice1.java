package LeetPractice260525;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class Practice1 {
	public static void main(String[] args) {
		List<Integer> input = Arrays.asList(4, 1, 5, 2, 5, 3, 4, 6, 7);
		List<Integer> UniqueHighestNumbers = input.stream()
				.distinct() //4,1,5,2,3,6,7
				.sorted(Comparator.reverseOrder()) //7,6,5,4,3,2,1
				.limit(3) //7,6,5
				.collect(Collectors.toList());
		System.out.println("UniqueHighestNumber : " + UniqueHighestNumbers);
	}

}
