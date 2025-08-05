package StartPractice090725;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class TopFrequentElements {
	public static void main(String[] args) {
		int[] nums = {1,1,1,2,2,3};
		int k =2;
		List<Integer> output = getTopFrequentElements(nums,k);
		System.out.println("Top Frequent Elements :" + output);
	}

	private static List<Integer> getTopFrequentElements(int[] nums, int k) {
		Map<Integer,Long> getFrequency = Arrays.stream(nums).boxed().collect(Collectors.groupingBy(Function.identity(),Collectors.counting()));
		return getFrequency.entrySet().stream().sorted((a,b)-> Long.compare(b.getValue(), a.getValue())).limit(k).map(Map.Entry::getKey).collect(Collectors.toList()) ;
	}

}
