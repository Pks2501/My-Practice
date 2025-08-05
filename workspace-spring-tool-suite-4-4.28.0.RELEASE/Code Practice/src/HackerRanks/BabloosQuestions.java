package HackerRanks;

public class BabloosQuestions {
	
	public static void main(String[] args) {
		int[] input = {1,2,3};
		int n = input.length;
		int [] answer = new int[n];
		
		for(int i=0;i<n;i++) {
			System.out.println("Input of i......" + input[i]);
			//System.out.println("Input of i+1......" + input[i+1]);
			if(input[i]<=n) {
				input[i]=input[i+1];
				answer[i] = input[i];
				System.out.println("Answer :" + answer[i]);
			}
			System.out.println("Final Answer :" + answer);
		}
 	}

}
