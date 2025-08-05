package LeetPractice09062025;

public class GCDemo {
    public static void main(String[] args) {
        Runtime runtime = Runtime.getRuntime();
        
        System.out.println("Memory before allocation: " + runtime.freeMemory());

        // Create some garbage
        for (int i = 0; i < 1000000; i++) {
            String s = new String("temp" + i);
        }

        System.out.println("Memory after allocation: " + runtime.freeMemory());

        System.gc(); // Suggest GC

        System.out.println("Memory after System.gc(): " + runtime.freeMemory());
    }

}
