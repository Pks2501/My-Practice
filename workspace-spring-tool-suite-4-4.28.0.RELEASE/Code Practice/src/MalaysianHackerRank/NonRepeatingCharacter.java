package MalaysianHackerRank;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Optional;
import java.util.function.Function;
import java.util.stream.Collectors;

public class NonRepeatingCharacter {
	public static void main(String[] args) {
		String input = "swiss";
		Optional<Character> output = getNonRepeatingCharacter(input);

        System.out.println(output
            .map(c -> "First non-repeating character: " + c)
            .orElse("No non-repeating character found."));
	}

	private static Optional<Character> getNonRepeatingCharacter(String input) {
		Map<Character,Long> frequencyCheck =  input.chars()
				.mapToObj(c -> (char) c)
				.collect(Collectors.groupingBy(Function.identity(),LinkedHashMap::new,Collectors.counting()));
		return frequencyCheck.entrySet().stream().filter(c -> c.getValue()==1).map(c -> c.getKey()).findFirst();
	}

}
