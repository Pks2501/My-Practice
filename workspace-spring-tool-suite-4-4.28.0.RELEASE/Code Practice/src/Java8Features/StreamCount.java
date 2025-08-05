package Java8Features;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class StreamCount {
	
	public static void main(String[] args) {
		List<String> names = List.of("Bablu","Mathi","Aavya");
		
		Optional<String> counts = names.stream().reduce((a,b)-> a+b);
		
		counts.ifPresent(System.out:: println);
		
		//System.out.println(names);
	}
	
}
