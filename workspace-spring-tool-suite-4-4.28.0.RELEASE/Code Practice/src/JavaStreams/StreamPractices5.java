package JavaStreams;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class StreamPractices5 {
	public static void main(String[] args) {
		List<String> animals = Arrays.asList("dog","cat","rabbit","lion","crow","peacock","Tiger");
		Map<Character, List<String>>  resultList = animals.stream().collect(Collectors.groupingBy(animal -> animal.charAt(0),Collectors.filtering(animal -> animal.length() >3, Collectors.toList())));
		resultList.forEach((letter,list) -> 
			System.out.println("ResultList -> :" + resultList));
	}

}
