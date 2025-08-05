package NeetCodes;

public class RotateArray {
	
	public static void main(String[] args) {
	     int[] arr = {1, 2, 3, 4, 5, 6, 7};
	        int k = 3;

	        System.out.println("Original array:");
	        printArray(arr);

	        rotate(arr, k);

	        System.out.println("Array after rotation:");
	        printArray(arr);
	}

	private static void rotate(int[] arr, int k) {
		 int n = arr.length;
	        k = k % n; // Handle cases where k > n

	        // Step 1: Reverse the entire array
	        reverse(arr, 0, n-1);

	        // Step 2: Reverse the first k elements
	        reverse(arr, 0, k - 1);

	        // Step 3: Reverse the remaining n - k elements
	        reverse(arr, k, n - 1);
		
	}

	private static void reverse(int[] arr, int start, int end) {

		while (start < end) {
	            int temp = arr[start];
	            arr[start] = arr[end];
	            arr[end] = temp;
	            start++;
	            end--;
	        }
		
	}

	private static void printArray(int[] arr) {
		for (int num : arr) {
            System.out.print(num + " ");
        }
        System.out.println();
		
	}

}
