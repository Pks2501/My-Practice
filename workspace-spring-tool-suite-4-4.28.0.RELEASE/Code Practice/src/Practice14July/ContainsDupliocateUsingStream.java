package Practice14July;

import java.util.Arrays;

public class ContainsDupliocateUsingStream {
	public static void main(String[] args) {
		int [] input = {1, 2, 3, 4, 1};
		boolean containsDuplicate = Arrays.stream(input).distinct().count()!=input.length;
		System.out.println(containsDuplicate);
	}

}
