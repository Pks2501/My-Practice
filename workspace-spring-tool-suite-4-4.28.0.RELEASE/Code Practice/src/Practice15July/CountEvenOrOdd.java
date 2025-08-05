package Practice15July;

public class CountEvenOrOdd {
	public static void main(String[] args) {
		int [] input = {1, 2, 3, 4, 5, 6};
		getCountEvenOrOdd(input);
		
		
	}

	private static void getCountEvenOrOdd(int[] input) {
		int evenCount = 0;
		int oddCount = 0;
		for(int i =0;i<input.length;i++) {
			if(input[i]%2==0) {
				evenCount++; 
			}else {
				oddCount++;
			}
		}
		System.out.println("EvenCount :" + evenCount);
		System.out.println("OddCount :" + oddCount);
	}

}
