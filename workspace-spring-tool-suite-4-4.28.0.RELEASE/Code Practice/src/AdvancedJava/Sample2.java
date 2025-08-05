package AdvancedJava;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class Sample2 {
	public static void main(String[] args) {
		int [] arr1 = {4,2,7,1};
		int [] arr2 = {8,4,7,3};
		List<Integer> result = removeDuplicates(arr1,arr2);
		System.out.println("Final Result is :" + result);
	}

	private static List<Integer> removeDuplicates(int[] arr1, int[] arr2) {
		List<Integer> removeDuplicates = new ArrayList<>();
		for(int ar : arr1) {
			removeDuplicates.add(ar);
		}
		for(int ar1 : arr2) {
			removeDuplicates.add(ar1);
		}
		
		System.out.println("RemoveDuplicates final List is  :" + removeDuplicates);
		List<Integer> finalResult = removeDuplicates.stream().distinct().sorted().collect(Collectors.toList());
		return finalResult;
		
		
	}

}
