package HackerRanks;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Anagrams {

	public static void main(String[] args) {
		String[] strs = { "eat", "tea", "tan", "ate", "nat", "bat" };
		List<List<String>> result = createAnagram(strs);
	}

	private static List<List<String>> createAnagram(String[] strs) {
		Map<String, List<String>> anagramMap = new HashMap<>();
		for (String str : strs) {
			System.out.println("String str :" + str);
			char[] ch = str.toCharArray();
			Arrays.sort(ch);
			String sortedKey = new String(ch);
			//System.out.println("Arrays sort using Arrays : " + Arrays.toString(ch));
			System.out.println("Arrays sort : " + sortedKey);
			anagramMap.computeIfAbsent(sortedKey, k -> new ArrayList<>()).add(str);

		}
		System.out.println("AnagamResult: " + new ArrayList<> (anagramMap.values()));
		return new ArrayList<> (anagramMap.values());
	}

}
