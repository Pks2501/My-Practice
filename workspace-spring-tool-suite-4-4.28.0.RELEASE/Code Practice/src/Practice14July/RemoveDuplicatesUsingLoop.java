package Practice14July;

public class RemoveDuplicatesUsingLoop {
	public static void main(String[] args) {
		  int[] input = {1, 1, 2, 2, 3, 4, 4};
	        int length = removeDuplicates(input);
	        System.out.print("Unique elements: ");
	        for (int i = 0; i < length; i++) {
	            System.out.print(input[i] + " ");
	        }
	}

	private static int removeDuplicates(int[] input) {
		int index = 1;
		for(int i =1;i<input.length;i++) {
			if(input[i]!=input[i-1]) {
				input[index] = input[i];
				index++;
			}
			
		}
		return index;
	}

}
