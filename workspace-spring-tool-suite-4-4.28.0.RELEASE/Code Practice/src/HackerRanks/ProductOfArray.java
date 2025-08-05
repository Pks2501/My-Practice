package HackerRanks;

public class ProductOfArray {
	public static void main(String[] args) {
		int [] nums = {1,2,3,4};
		int [] resultArray = getProductOfArray(nums);
	}

	private static int[] getProductOfArray(int[] nums) {
		int nLength = nums.length;
		int [] answer = new int [nLength]; 
		int leftProduct = 1;
		for(int i=0;i<nLength;i++) {
			answer[i] = leftProduct;
			leftProduct=leftProduct*nums[i];
		}
		
		int rightProduct = 1;
		return null;
	}

}
