package JavaStreams;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class StreamPractice11 {
	public static void main(String[] args) {
		List<String> animals = Arrays.asList("Lion", "Tiger", "Dog", "Cat", "cat", "Drcagon");
		//Map<Character,Long> result = animals.stream().flatMap(animal -> animal.chars().mapToObj(c -> (char) c))
				//.collect(Collectors.groupingBy(c ->c, Collectors.counting()));
		Map<Character,Long> result = animals.stream().flatMap(animal -> animal.chars().mapToObj(c -> (char) c))
				.collect(Collectors.groupingBy(c ->c,Collectors.counting()));
		System.out.println("Final Result : " + result);

	}

}
