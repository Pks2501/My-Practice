package JavaStreamsExercises;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class Execrise2 {
	public static void main(String[] args) {
		List<String> animals = Arrays.asList("dog","cat","lion","tiger","peacock","giraafe","crocodile");
		List<String> animalList = animals.stream().map(animal -> animal.toUpperCase()).sorted().collect(Collectors.toList());
		animalList.forEach(List -> System.out.println("List of Animals -> " + animalList));
	}

}
