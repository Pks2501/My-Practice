package Practice240525;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class StreamPractice7 {
	public static void main(String[] args) {
		List<String> names = Arrays.asList("apple","amana","banana","kamana","orange");
		List<String> result = getPrefixLength(names);
		System.out.println(result);
	}

	private static List<String> getPrefixLength(List<String> names) {
		return names.stream().filter(name -> name.startsWith("a")).filter(name -> name.length() > 3).collect(Collectors.toList());
	}

}
