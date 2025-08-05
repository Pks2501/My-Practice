package NeetCodes;

public class RotateArray2 {
    public static void rotate(int[] arr, int k) {
        int n = arr.length;
        k = k % n; // Handle cases where k > n
        for (int i = 0; i < k; i++) {
            int last = arr[n - 1];
            // Shift all elements to the right
            for (int j = n - 1; j > 0; j--) {
                arr[j] = arr[j - 1];
            }
            arr[0] = last; // Place the last element at the front
        }
    }

    public static void printArray(int[] arr) {
        for (int num : arr) {
            System.out.print(num + " ");
        }
        System.out.println();
    }

    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4, 5, 6, 7};
        int k = 3;

        System.out.println("Original array:");
        printArray(arr);

        rotate(arr, k);

        System.out.println("Array after rotation:");
        printArray(arr);
    }
}