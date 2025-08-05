package MalaysianHackerRank;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class FrequentElements {
	public static void main(String[] args) {
		int [] input = {1,1,1,2,2,3};
		int k =2;
		List<Integer> result = getFrequentElements(input,k);
		System.out.println(result);
	}

	private static  List<Integer> getFrequentElements(int[] input,int k) {
		Map<Integer, Long> frequencyCheck =  Arrays.stream(input).boxed()
				.collect(Collectors.groupingBy(Function.identity(),Collectors.counting()));
		
		return frequencyCheck.entrySet().stream().sorted((a, b) -> Long.compare(b.getValue(), a.getValue())) .limit(k)
                .map(Map.Entry::getKey)
                .collect(Collectors.toList());
	}

}
