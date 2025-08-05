package JavaStreams;

import java.util.Arrays;
import java.util.List;

public class StreamPractices2 {
	public static void main(String[] args) {
		List<String> animals = Arrays.asList("cat","dog","lion","peacock","Tiger");
		
		long count = animals.stream().filter(animal -> animal.length() >= 4).count();
		
		System.out.println("Animals Count ->" + count);
	}

}
