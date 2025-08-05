package LeetPractice270525;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class Practice1 {
	   public static Map<String, Long> countShapes(List<String> shapes) {
	        if (shapes == null || shapes.isEmpty()) {
	            throw new IllegalArgumentException("Shape list cannot be null or empty.");
	        }

	        return shapes.stream()
	                .filter(shape -> shape != null && !shape.isBlank()) // Remove nulls and blanks
	                .map(String::toLowerCase)                          // Normalize case
	                .collect(Collectors.groupingBy(
	                        Function.identity(),                      // Group by the shape name
	                        Collectors.counting()                     // Count occurrences
	                ));
	    }

	    public static void main(String[] args) {
	        List<String> shapeList = Arrays.asList(
	                "Circle", "circle", "SQUARE", "rectangle", "Square",
	                "CIRCLE", "Triangle", "rectangle", "triangle", "", null);

	        Map<String, Long> shapeCount = countShapes(shapeList);

	        shapeCount.forEach((shape, count) ->
	                System.out.println(shape + " = " + count));
	    }
}
