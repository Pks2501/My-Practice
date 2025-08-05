package LeetPractice02062025;

public class BabluPractice {
	public static void main(String[] args) {
		String input = "SUNITHAA BABLU";
		System.out.println(getNameCounts(input));
	}

	private static long getNameCounts(String input) {
		return input.chars()
				.mapToObj(c->(char) c)
				.filter(c -> !Character.isWhitespace(c))
				.count();
	}

}
