package JavaStreams;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class StreamPractices1 {
	
	public static void main(String[] args) {
		List<String> animals = Arrays.asList("dog","cat","bird","peacock","lion");
		//Get Shorter than 04 letters
		List<String> animalsNewList = animals.stream().filter(letter -> letter.length() < 4)
		.map(letter -> letter.toUpperCase())
		.sorted()
		.collect(Collectors.toList());
		System.out.println("AnimalsList :" +  animalsNewList);
		
	}

}
