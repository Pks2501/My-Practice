package Java8Features;

import java.util.Arrays;
import java.util.List;

public class ForEachMethod {
	
	public static void main(String[] args) {
		List<String> names =Arrays.asList("Pradeev","Manoj","Saravanan");
		
		names.forEach(name -> System.out.println(name));
	}

}
