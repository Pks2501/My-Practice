package JavaStreamsExercises;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class Exercise7 {
	public static void main(String[] args) {
		List<String> animals = Arrays.asList("dog","cat","lion","tiger","peacock","giraafe","crocodile");
		Map<Character, Long> animalCount = animals.stream()
			    .flatMap(animal -> animal.chars().mapToObj(c -> (char) c))
			    .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
		
		System.out.println("Animal Count : " + animalCount);
	}

}
