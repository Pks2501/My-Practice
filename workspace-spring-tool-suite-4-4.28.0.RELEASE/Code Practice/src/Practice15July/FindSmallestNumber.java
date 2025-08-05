package Practice15July;

public class FindSmallestNumber {
	public static void main(String[] args) {
		int [] input = {10, 5, 20, 8, 15};
		getFindSmallestNumber(input);
	}

	private static void getFindSmallestNumber(int[] input) {
		int smallest = input[0];
		for(int i=1;i<input.length;i++) {
			if(input[i]<smallest) {
				smallest = input[i];
			}
		}
		System.out.println("Smallest Element is :" + smallest);
		
	}

}
