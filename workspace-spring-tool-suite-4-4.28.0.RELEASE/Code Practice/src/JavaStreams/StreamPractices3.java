package JavaStreams;

import java.util.Arrays;
import java.util.List;

public class StreamPractices3 {
	
	public static void main(String[] args) {
		List<String> animals = Arrays.asList("dog","cat","rabbit","lion","crow","peacock","Tiger");
		int totalLength = animals.stream()
		.filter(animal -> animal.length() > 4)
		.map(animal -> animal.substring(0, 3))
		.peek(System.out :: println)
		.map(animal -> animal.length())
		.reduce(0,(a,b) -> a + b);
		System.out.println("Total Length ->  " + totalLength);
	}
	
	

}
