package HackerRanks;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

public class AddTwoNumbers {
	public static void main(String[] args) {
		int [] nums = {3,5,2,4};
		System.out.println(nums.length);
		int target = 6;
		System.out.println(Arrays.toString(twoSum(nums,target)));
	}

	private static int[] twoSum(int[] nums, int target) {
		
		if(nums==null||nums.length<2){
			return new  int[0];
		}
		Map<Integer,Integer> map = new HashMap<>();
		for(int i=0;i<nums.length;i++) {
			int complement = target-nums[i];
			System.out.println("Complement :" + complement);
			if(map.containsKey(complement)) {
				System.out.println("Map :" + map.get(complement));
				return new int[] {map.get(complement),i};
			}
			System.out.println("After Map :" + map.put(nums[i], i));
			map.put(nums[i], i);
		}
		return new int[0];
	
	}
	

	

}
