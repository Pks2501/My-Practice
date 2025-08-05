package LeetPractice02062025;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class FlattenLists {
	public static void main(String[] args) {
		List<List<Integer>> input = Arrays.asList( Arrays.asList(1, 12),
			    Arrays.asList(14, 3, 9),
			    Arrays.asList(16, 5));
		List<Integer> result = getFlattenListofEvenNumber(input);
		System.out.println(result);
	}

	private static List<Integer> getFlattenListofEvenNumber(List<List<Integer>> input) {
		return input.stream()
				.flatMap(list -> list.stream())
				.filter(nums -> nums>10 && nums%2 ==0)
				.collect(Collectors.toList());
	}

}
