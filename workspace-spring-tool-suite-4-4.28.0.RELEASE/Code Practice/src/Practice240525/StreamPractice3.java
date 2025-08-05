package Practice240525;

import java.util.Arrays;
import java.util.stream.Stream;

public class StreamPractice3 {
	public static void main(String[] args) {
		String[] array = {"a","b","c","d"};
		Stream<String> stream = Arrays.stream(array);
		stream.forEach(System.out::println);
	}

}
