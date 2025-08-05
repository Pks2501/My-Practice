
package JavaStreams;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class StreamPractice7 {
	public static void main(String[] args) {
		List<String> animals = Arrays.asList("Lion", "Tiger", "Dog", "Cat", "Peacock", "Dragon");
		List<String>resultList = animals.stream().flatMap(a1 -> animals.stream().map(a2 -> a1 + "-" + a2)).filter(pair -> pair.length() > 6)
				.collect(Collectors.toList());
		resultList.forEach(pairs -> System.out.println("ResultList :" + resultList));
	}

}
