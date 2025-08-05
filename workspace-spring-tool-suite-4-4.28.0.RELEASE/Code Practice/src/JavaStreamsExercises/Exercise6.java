package JavaStreamsExercises;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class Exercise6 {
	public static void main(String[] args) {
		List<String> animals = Arrays.asList("dog","cat","lion","tiger","peacock","giraafe","crocodile");
		List<Character> uniqueCharacters = animals.stream().flatMap(animal -> animal.chars()
				.mapToObj(characters -> (char) characters))
				.distinct().collect(Collectors.toList());
		System.out.println("Unique Charactersss ----> " + uniqueCharacters);
	}

}
