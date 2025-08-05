package JavaStreamsExercises;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class Exercise4 {
	public static void main(String[] args) {
		List<String> animals = Arrays.asList("dog","cat","lion","tiger","peacock","giraafe","crocodile");
		Map<Integer,List<String>>animalsGrouping = animals.stream().collect(Collectors.groupingBy(animal -> animal.length()));
		System.out.println("AnimalS Grouping ::" + animalsGrouping);
	}

}
