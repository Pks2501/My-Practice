import java.util.Arrays;

public class DorusTree2 {
	public static void main(String[] args) {
		String s = "i love dorustree";// get count of last character
		getCount(s);

	}

	private static void getCount(String s) {
		int count = Arrays.stream(s.trim().split("\\s+")).reduce((first, second) -> second) // get last element
				.map(String::length).orElse(0);

		System.out.println("Count of words :" + count);

	}

}
