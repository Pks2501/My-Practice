package JavaStreams;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.stream.Collectors;

public class StreamPractice6 {
	public static void main(String[] args) {
		List<String> animals = Arrays.asList("Lion","Tiger","Dog","Cat","Peacock","Dragon");
		Map<Character,String> animalsResult = animals.stream()
				.collect(Collectors.groupingBy(animal -> animal.charAt(0),TreeMap::new,
						Collectors.joining(", ")
						));
		//animalsResult.forEach((letter, names) -> 
	    //System.out.println("Letter '" + letter + "': " + names));
		animalsResult.forEach((letter, names) -> 
				System.out.println("Animals Result -> " + letter  + ":" +  names));
	}
	

}
