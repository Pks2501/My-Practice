package StartPractice11072025;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Optional;
import java.util.function.Function;
import java.util.stream.Collectors;

public class NonRepeatingCharacter {
	public static void main(String[] args) {
		String s = "interview";
		Optional<Character> result = getNonRepeatingCharacter(s);
		System.out.println(result.map(c -> "First Non-Repeating value is " + c)
		.orElse("No non-repeating character found."));
	}

	private static Optional<Character> getNonRepeatingCharacter(String s) {
		Map<Character,Long> repeatingCharcter =  s.chars().mapToObj(c -> (char)c).collect(Collectors.groupingBy(Function.identity(),LinkedHashMap:: new, Collectors.counting()));
		return repeatingCharcter.entrySet().stream().filter(c->c.getValue()==1).map(c -> c.getKey()).findFirst();
	}

}
