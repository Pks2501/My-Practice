import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class LeetCodings240525 {
	public static void main(String[] args) {
		List<Person240525> persons = Arrays.asList(new Person240525("Bablu",25),
				new Person240525("Ravi",33),
				new Person240525("Bojan",24),
				new Person240525("Kavii",42));
		
		Map<String,List<String>> result = groupByAgeBracket(persons);
		System.out.println(result);
	}

	private static Map<String, List<String>> groupByAgeBracket(List<Person240525> persons) {
		return persons.stream()
				.collect(Collectors.groupingBy(
						person -> getAgeBracket(person.age),
						Collectors.mapping(person -> person.name, Collectors.toList())
				
				));
	}

	private static String getAgeBracket(int age) {
		if(age < 30) return "young";
		else if(age < 60) return "Adult";
		else return "Senior";
	}

}
