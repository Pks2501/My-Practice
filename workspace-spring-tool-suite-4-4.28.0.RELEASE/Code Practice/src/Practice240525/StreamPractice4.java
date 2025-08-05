package Practice240525;

import java.util.stream.Stream;

public class StreamPractice4 {
	
	public static void main(String[] args) {
		Stream<String> stream1 = Stream.of("x","y","z");
		stream1.forEach(System.out::println);
		
		Stream<Integer> stream2 = Stream.of(100,200,300);
		stream2.forEach(System.out::println);
	}

}
