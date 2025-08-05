package JavaStreamsExercises;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class Execrise5 {
	public static void main(String[] args) {
		List<String> animals = Arrays.asList("dog", "cat", "lion", "tiger", "peacock", "giraafe", "crocodile");
		List<String> pairs = animals.stream()
				.flatMap(animal1 -> animals.stream().filter(animal2 -> !animal2.equals(animal1))
						.map(animal2 -> animal1 + "-" + animal2).filter(pair -> pair.length() > 5))
				.collect(Collectors.toList());
		System.out.println("Final Pairs : " + pairs);
	}

}
