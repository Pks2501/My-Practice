package Practice14July;

import java.util.HashSet;
import java.util.Set;

public class ContainsDuplocate {
	public static void main(String[] args) {
		int[] input = { 1, 2, 3, 4, 1 };
		boolean output = getContainsDuplocate(input);
		System.out.println(output);
	}

	private static boolean getContainsDuplocate(int[] input) {
		Set<Integer> set = new HashSet<>();
		for (int i : input) {
			if (set.contains(i)) {
				return true;
			}
			set.add(i);
		}
		return false;
	}

}
