package MalaysianHackerRank;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.stream.Collectors;

public class SortedByScore {
	public static void main(String[] args) {
		  Map<String, Integer> scores = new HashMap<>();
	        scores.put("Alice", 85);
	        scores.put("Bob", 95);
	        scores.put("Charlie", 75);
	        scores.put("David", 90);
	        Map<String, Integer> sortedByScoreDesc = getSortedByScore(scores);
	        System.out.println(sortedByScoreDesc);
		
	}

	private static Map<String, Integer> getSortedByScore(Map<String, Integer> scores) {
		return scores.entrySet().stream().sorted((a,b) -> Integer.compare(b.getValue(), a.getValue()))
				.collect(Collectors.toMap(Map.Entry::getKey, Map.Entry::getValue,(e1,e2)->e1,LinkedHashMap::new));
	}

}
