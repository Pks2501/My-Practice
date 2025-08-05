package JavaStreams;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class StreamPractice9 {
	public static void main(String[] args) {
		List<String> animals = Arrays.asList("Lion","Tiger","Dog","Cat","Peacock","Dragon");
		Map<Integer,Double> animalResult = animals.stream().collect(Collectors.groupingBy(animal -> animal.length(),
				Collectors.averagingDouble(animal -> String.valueOf(animal.charAt(0)).length())));
		System.out.println("Result List : " + animalResult);

	}

}
