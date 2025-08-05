package Practice240525;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Stream;

public class StreamPractice2 {
	
	public static void main(String[] args) {
		List<Integer> list = Arrays.asList(10,20,30,40);
		Stream<Integer>parallelStream = list.parallelStream();
		parallelStream.forEach(System.out::println);
	}

}
