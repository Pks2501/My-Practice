package Java8Features;

import java.util.List;
import java.util.stream.Collectors;

public class StreamDistinct {
	
	public static void main(String[] args) {
	
		List<Integer> names = List.of(2,2,5,8,9,7,7,4,6,2,1);
		
		List<Integer> distinctNames = names.stream().distinct().collect(Collectors.toList());
		
		System.out.println(distinctNames);
	}

}
