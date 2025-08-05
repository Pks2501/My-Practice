package Practice240525;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class StreamExercise3 {
	public static void main(String[] args) {
		List<Integer> numbers = Arrays.asList(1, 1, 1, 2, 2, 3, 3, 3, 3, 4, 5);
		int topN = 2;
		List<Integer> result = getFrequentElements(numbers,topN);
		System.out.println(result);
		
	}

	private static List<Integer> getFrequentElements(List<Integer> numbers,int topN) {
		return numbers.stream()
				.collect(Collectors.groupingBy(n -> n, Collectors.counting()))
				.entrySet().stream()
				.sorted(Map.Entry.<Integer,Long>comparingByValue().reversed())
				.limit(topN)
				.map(Map.Entry::getKey)
				.collect(Collectors.toList());
		
	}

}
