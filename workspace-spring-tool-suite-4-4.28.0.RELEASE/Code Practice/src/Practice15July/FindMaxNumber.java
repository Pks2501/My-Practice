package Practice15July;

public class FindMaxNumber {
	public static void main(String[] args) {
		int [] input = {10, 5, 20, 8, 15};
		getFindMaxNumber(input);
	}

	private static void getFindMaxNumber(int[] input) {
		int largest = input[0];
		for(int i=1;i<input.length;i++) {
			System.out.println("Before Loop " + input[i]);
			System.out.println(input[i+1]);
			if(input[i]>largest) {
				System.out.println("After Loop " + input[i]);
				largest = input[i];
				System.out.println(largest);
			}
		}
		System.out.println("Largest :" + largest);
	}

}
