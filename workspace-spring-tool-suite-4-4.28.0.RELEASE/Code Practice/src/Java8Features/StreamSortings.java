package Java8Features;

import java.util.List;
import java.util.stream.Collectors;

public class StreamSortings {
	
	public static void main(String[] args) {
		List<Integer> names = List.of(5,8,6,2,7);
		
		List<Integer> sortNames = names.stream().sorted().collect(Collectors.toList());
		
		System.out.println(sortNames);
	}

}
