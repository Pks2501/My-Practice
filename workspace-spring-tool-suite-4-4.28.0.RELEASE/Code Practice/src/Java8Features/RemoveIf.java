package Java8Features;

import java.util.ArrayList;
import java.util.List;

public class RemoveIf {
	
	public static void main(String[] args) {
		List<Integer> removeIf = new ArrayList<>(List.of(2,6,8,10));
		
		removeIf.removeIf(rf -> rf%2==0);
		
		System.out.println(removeIf);
	}

}
