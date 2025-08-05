package Practice15July;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

public class CombineTwoArrays {
	public static void main(String[] args) {
		int [] arr1 = {3, 5, 1, 7};
		int [] arr2 = {2, 5, 8, 1};
		getCombineTwoArrays(arr1,arr2);
	}

	private static void getCombineTwoArrays(int[] arr1, int[] arr2) {
		List<Integer> list = new ArrayList<>();
		
		for(int arr:arr1) {
			list.add(arr);
		}
		
		
		for(int arr:arr2) {
			list.add(arr);
		}
		System.out.println("Final List :" + list);
		List<Integer> finalResult = list.stream().distinct().sorted().collect(Collectors.toList());
		System.out.println("Final Result : " + finalResult);
	}

}
