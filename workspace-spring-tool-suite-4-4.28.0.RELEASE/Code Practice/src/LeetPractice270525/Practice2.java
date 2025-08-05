package LeetPractice270525;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class Practice2 {
	
	public static void main(String[] args) {
		List<String> sentences = Arrays.asList("Java is great!",
			    "Streams in Java are powerful.",
			    "Is Java difficult?");
		Map<String,Long> counts = getCountWordFrequencies(sentences);
		counts.forEach((word,count) -> 
				System.out.println(word + " = " + count));
		
	}

	private static Map<String, Long> getCountWordFrequencies(List<String> sentences) {
		return sentences.stream()
			    .map(String::toLowerCase)                  // Convert each sentence to lowercase (still 1 sentence per element)
			    .map(sentence -> sentence.replaceAll("[\\p{Punct}]", "")) // Remove punctuation (still sentences)
			    .flatMap(sentence -> Arrays.stream(sentence.split("\\s+"))) // Split each sentence into words, flatten all words into one stream
			    .filter(word -> !word.isBlank())           // Remove empty words or spaces
			    .collect(Collectors.groupingBy(            // Group words
			        Function.identity(),                    // by word itself
			        Collectors.counting()));                // and count occurrences
	}
	
	

}
