package JavaStreams;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class StreamPractice10 {
	public static void main(String[] args) {
		List<String> animals = Arrays.asList("Lion", "Tiger", "Dog", "Cat", "cat", "Dragon");
		List<String> resultList = animals.stream().map(animal -> animal.charAt(0)).distinct().flatMap(letter -> animals.stream()
				.filter(animal -> animal.charAt(0) == letter && animal.length() > 3)
				.map(animal -> letter + "-" + animal)).collect(Collectors.toList());
		resultList.forEach(pair -> System.out.println("Final Pair ----> " + resultList));
	}

}
