package JavaStreams;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class StreamPractices4 {
	
	public static void main(String[] args) {
		List<String> animals = Arrays.asList("dog","cat","rabbit","lion","crow","peacock","Tiger");
	Map<Integer,List<String>> groupedByLength = animals.stream().collect(Collectors.groupingBy(animal -> animal.length()));
	System.out.println("GroupingLength ->" +  groupedByLength);

	}

}
