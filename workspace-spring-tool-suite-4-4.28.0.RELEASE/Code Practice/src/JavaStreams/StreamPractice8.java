package JavaStreams;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class StreamPractice8 {
	public static void main(String[] args) {
		List<String> animals = Arrays.asList("Lion", "Tiger", "Dog", "Cat", "cat", "Dragon");
		List<String> resultList = animals.stream().flatMap(animal1 -> animals.stream().filter(animal2 -> !animal1.equals(animal2)).map(animal2 -> animal1 + "- " + animal2)).collect(Collectors.toList());
		resultList.forEach(PairList -> System.out.println("Result Pair List : " + resultList));
	}

}
