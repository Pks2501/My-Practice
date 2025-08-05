package Java8Features;

import java.util.List;
import java.util.stream.Collectors;

public class StreamMap {
	
	public static void main(String[] args) {
		List<String> names = List.of("Bablu","Mathi","Kamali");
		
		List<Integer> mapNames = names.stream().map(String :: length).collect(Collectors.toList());
		
		System.out.println(mapNames);
	}

}
