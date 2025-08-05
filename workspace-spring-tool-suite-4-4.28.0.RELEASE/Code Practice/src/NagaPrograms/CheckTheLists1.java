package NagaPrograms;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public class CheckTheLists1 {
	
	public static void main(String[] args) {
		List<String> shapes = Arrays.asList("Circle", "Square", "Rectangle", "Circle", "Circle", "Square", "Rectangle", "Rectangle", "Circle");
		checkShapes(shapes);
	}

	private static void checkShapes(List<String> shapes) {
		
		Map<String , Integer> map = new TreeMap<>();
		
		for(String shape : shapes) {
			map.put(shape, map.getOrDefault(shape,0) + 1);
		}
		
		map.forEach((shape,count) -> System.out.println(shape + "_" + count));
	}

}
