package TwoPointers;

public class MoveZeroes {
	public static void main(String[] args) {
		int [] nums = {0, 1, 0, 3, 12};
		movezeroes(nums);
		for(int n : nums) {
		System.out.println("Numbers :" + n);
		
		}
		
	}

	private static void movezeroes(int[] nums) {
		int temp = 0;
		int right = nums.length-1;
		for(int nonZero =0;nonZero<nums.length-1;nonZero++) {
			if(nums[nonZero]==temp) {
				nums[right]=nums[nonZero];
				right--;
			}else {
				
			}
		}
		
	}

}
