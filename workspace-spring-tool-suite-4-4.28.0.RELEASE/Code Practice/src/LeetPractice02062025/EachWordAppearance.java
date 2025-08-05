package LeetPractice02062025;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.function.Function;
import java.util.stream.Collectors;

public class EachWordAppearance {
	public static void main(String[] args) {
		List<String> input = Arrays.asList("hello world", "hello again", "world of code");
		 Map<String,Long> result = getEachWordAppearance(input);
		System.out.println(result);
	}

	private static Map<String, Long> getEachWordAppearance(List<String> input) {
		return input.stream()
		.flatMap(sentence -> Arrays.stream(sentence.toLowerCase().split("\\s+")))
		.collect(Collectors.groupingBy(Function.identity()
				,Collectors.counting()));
	}

}
