package Java8Features;

import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

public class StreamCollect {
	
	public static void main(String[] args) {
		List<String> names = List.of("Bablu","Mathi","Aavya","Mathi");
		
		Set<String> CollectNames = names.stream().collect(Collectors.toSet());
		
		System.out.println(CollectNames);
	}
	
}
