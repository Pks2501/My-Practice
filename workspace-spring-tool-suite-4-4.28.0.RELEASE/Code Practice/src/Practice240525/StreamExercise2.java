package Practice240525;

import java.net.Socket;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;

public class StreamExercise2 {
	public static void main(String[] args) {
		List<Integer> numbers = Arrays.asList(20,20,20,20);
		Optional<Integer> secondLargest = findSecondLargest(numbers);
		secondLargest.ifPresentOrElse(n -> System.out.println("Second Largest Number : " + n), () -> System.out.println("No Second Largest Number"));
	}

	private static Optional<Integer> findSecondLargest(List<Integer> numbers) {
		return numbers.stream()
				.distinct() //10,20,40,30
				.sorted(Comparator.reverseOrder()) //40,30,20,10
				.skip(1) //30,20,10
				.findFirst(); //30
				
	}

}
