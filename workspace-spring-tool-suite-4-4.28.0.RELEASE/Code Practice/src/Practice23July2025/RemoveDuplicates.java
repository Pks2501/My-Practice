package Practice23July2025;

import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class RemoveDuplicates {
	public static void main(String[] args) {
		String str = "programming";
		String result = getRemoveDuplicates(str);
		System.out.println(result);
		
	}

	private static String getRemoveDuplicates(String str) {
		Map<Character,Long> getCharCounts =  str.chars().mapToObj(ch -> (char) ch).collect(Collectors.groupingBy(ch -> ch,Collectors.counting()));
		return getCharCounts.entrySet().stream().filter(ch -> ch.getKey()==1).map(ch -> ch.toString()).collect(Collectors.joining());
	}
	

}
