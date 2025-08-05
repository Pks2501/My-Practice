package BahrainInterviewPreparation;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class PracticeAnagrams {
	public static void main(String[] args) {
		List<String> input = Arrays.asList("eat", "tea", "tan", "ate", "nat", "bat");
		List<List<String>> result = groupingAnagrams(input);
		result.forEach(System.out::println);
		//System.out.println();

	}

	private static List<List<String>> groupingAnagrams(List<String> input) {
		Map<String, List<String>> anagramGroups =  input.stream()
				.filter(inp ->inp!=null)
				.map(inp -> inp.trim())
				.filter(inp->!inp.isEmpty())
				.collect(Collectors.groupingBy(
						PracticeAnagrams::normalizeKey,
						LinkedHashMap::new,
						Collectors.toList()
						));
		return new ArrayList<>(anagramGroups.values());
	}
	  private static String normalizeKey(String str) {
	        char[] chars = str.replaceAll("[^a-zA-Z]", "")  // remove non-letters
	                          .toLowerCase()
	                          .toCharArray();
	        Arrays.sort(chars);
	        return new String(chars);
	    }

	

}
