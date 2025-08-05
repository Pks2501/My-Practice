
public class BabloosQuestions {
	
	public static void main(String[] args) {
	        int[] input = {1, 2, 3};
	        int n = input.length;
	        int[] answer = new int[n - 1]; // Only n-1 comparisons

	        for (int i = 0; i < n - 1; i++) {
	            if (input[i] > input[i + 1]) {
	                answer[i] = input[i];
	            } else {
	                answer[i] = input[i + 1];
	            }
	            System.out.println("Greater between " + input[i] + " and " + input[i + 1] + " is: " + answer[i]);
	        }
	    }
}
