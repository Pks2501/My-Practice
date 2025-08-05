package Practice23July2025;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class FilterRemoveDuplicates {
	public static void main(String[] args) {
		List<String> names = Arrays.asList("john", "emma", "alex", "john", "emma", "alex", "mike");
		List<String> result = getFilterRemoveDuplicates(names);
		System.out.println(result);

	}

	private static List<String> getFilterRemoveDuplicates(List<String> names) {
		return names.stream().filter(name -> name.length()>3).distinct().collect(Collectors.toList());
	}

}
