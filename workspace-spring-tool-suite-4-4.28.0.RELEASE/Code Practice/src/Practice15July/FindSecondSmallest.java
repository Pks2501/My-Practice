package Practice15July;

public class FindSecondSmallest {
	public static void main(String[] args) {
		int[] input = {12, 5, 8, 19, 2};
		getSecondSmallest(input);
	}

	private static void getSecondSmallest(int[] input) {
		int smallest = input[0];
		//int secondSmallest = 0;
		for(int i=1;i<input.length;i++) {
			if(input[i]<smallest) {
				smallest = input[i];
			}
		}
		System.out.println("First smallest element is " + smallest);
				
		
	}

}
