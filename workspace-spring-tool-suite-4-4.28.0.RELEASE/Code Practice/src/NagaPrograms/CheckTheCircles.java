package NagaPrograms;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class CheckTheCircles {
	
	public static void main(String[] args) {
		List<String> shapes = Arrays.asList("Circle", "Square", "Rectangle", "Circle", "Circle", "Square", "Rectangle", "Rectangle", "Circle");
		checkShapes(shapes);
	}

	private static void checkShapes(List<String> shapes) {
		 Map<String,Long> shapesList = shapes.stream().collect(Collectors.groupingBy(shape -> shape, Collectors.counting()));
		 
		 shapesList.forEach((shape,count) -> System.out.println(shape + "-"+ count));
		
	}

}
