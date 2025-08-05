package Practice14July;

import java.util.LinkedHashSet;
import java.util.Set;

public class RemoveDuplicates {
	public static void main(String[] args) {
		int[] input = { 1, 1, 2, 2, 3, 4, 4 };
		Set<Integer> set = new LinkedHashSet<>();
		for (int i = 0; i < input.length; i++) {
			set.add(input[i]);

		}
		System.out.println(set);
	}

}

//int [] output = Arrays.stream(input).distinct().collect(Collectors.groupingBy(Function.identity(),new::LinkedHashSet<E>));