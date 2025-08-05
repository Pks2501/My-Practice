package Practice17July;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class PracticeAnagrams {
	public static void main(String[] args) {
		List<String> input = List.of("eat", "tea", "tan", "ate", "nat", "bat");
		List<List<String>> output = getPracticeAnagrams(input);
		System.out.println(output);
	}

	private static List<List<String>> getPracticeAnagrams(List<String> input) {
		Map<String, List<String>> result = input.stream()
				.filter(word -> word!=null)
				.map(word -> word.trim())
				.filter(word -> !word.isEmpty())
				.collect(Collectors.groupingBy(PracticeAnagrams::GetValues,LinkedHashMap::new,Collectors.toList()));
		return new ArrayList<>(result.values());
		
	}
	
	  private static String GetValues(String str) {
	        char[] chars = str.replaceAll("[^a-zA-Z]", "")  // remove non-letters
	                          .toLowerCase()
	                          .toCharArray();
	        Arrays.sort(chars);
	        return new String(chars);
	    }
}
				


