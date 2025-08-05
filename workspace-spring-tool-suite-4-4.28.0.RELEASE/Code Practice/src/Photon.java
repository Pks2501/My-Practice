import java.util.Arrays;
import java.util.List;

public class Photon {
	public static void main(String[] args) {
		//Write a method implementation for the below usage to accept N number of arguments with different types. 
		//  Input: 
		formatPrint("The concatinated string: %s-%s-%s", 1, 1.2, 2.1f); 
		//formatPrint("The concatinated string: %s-%s-%s-%s", 1, 1.2, 2.1f, 112L); 
		//formatPrint("The concatinated string: %s-%s-%s-%s-%s", 1, 1.2, 2.1f, 112L, "cool!"); 
		//  Output: 
		// The concatenated string: 1-1.2-2.1 
		// The concatenated string: 1-1.2-2.1112 
		// The concatenated string: 1-1.2-2.1-112-cool!
		
		List<Object> list = Arrays.asList("The concatinated string: %s-%s-%s", 1, 1.2, 2.1f);
	}

	private static void formatPrint(String string, int i, double d, float f) {
		Arrays.stream(string.trim().split("\\s+"));
		//System.out.println("Final Characters :" + chars);
	}
	

}
