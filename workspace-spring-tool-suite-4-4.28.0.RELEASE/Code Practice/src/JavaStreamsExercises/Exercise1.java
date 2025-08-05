package JavaStreamsExercises;

import java.util.Arrays;
import java.util.List;

public class Exercise1 {
	public static void main(String[] args) {
		List<String> animals = Arrays.asList("dog","cat","lion","tiger","peacock","giraafe","crocodile");
		long animalCount = animals.stream().filter(animal -> animal.length() < 4).count();
		System.out.println("Animal Count :" + animalCount);
	}

}
