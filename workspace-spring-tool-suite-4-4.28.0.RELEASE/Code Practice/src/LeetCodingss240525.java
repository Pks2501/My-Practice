import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class LeetCodingss240525 {
	public static void main(String[] args) {
		List<Skills2405253> uniqueSkills = Arrays.asList(new Skills2405253("Bablu", Arrays.asList("Java","Spring","SQL")),
				new Skills2405253("Rajan", Arrays.asList("JavaScript","React","Node.js")),
				new Skills2405253("Javed", Arrays.asList("Java","Docker","Kubernates")),
				new Skills2405253("Bablu", Arrays.asList("React","Node.js","MongoDB"))
				);
		
		System.out.println(getAllUniqueSkills(uniqueSkills));
	}

	private static List<String> getAllUniqueSkills(List<Skills2405253> uniqueSkills) {
		return uniqueSkills.stream()
				.flatMap(e -> e.skills.stream())
				.distinct()
				.sorted()
				.collect(Collectors.toList());
	}

}
