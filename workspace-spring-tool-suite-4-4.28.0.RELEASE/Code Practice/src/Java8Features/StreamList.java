package Java8Features;

import java.util.List;
import java.util.stream.Stream;

public class StreamList {
	
	public static void main(String[] args) {
		List<String> names = List.of("Bobby","Bablu","Thavasu");
		
		Stream<String> stream = names.stream();
		stream.forEach(System.out::println);
	}

}
