package Java8Features;

import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class StreamResuce {
	
	public static void main(String[] args) {
		long names = Stream.of("Bablu","Mathi","Aavya").count();
		
		System.out.println(names);
	}
	
}
