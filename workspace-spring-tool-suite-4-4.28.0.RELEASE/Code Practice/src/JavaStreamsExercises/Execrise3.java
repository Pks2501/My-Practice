package JavaStreamsExercises;

import java.util.Arrays;
import java.util.List;

public class Execrise3 {
	public static void main(String[] args) {
		List<String> animals = Arrays.asList("dog","cat","lion","tiger","peacock","giraafe","crocodile");
		long animalCount = animals.stream().filter(animal -> animal.length()>4).map(animal -> animal.length()).reduce(0 , (letter,animal) -> animal + letter);
		System.out.println("Animal Count :  " + animalCount);
		
	}

}
