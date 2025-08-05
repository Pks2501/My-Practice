package Java8Features;

import java.util.HashMap;
import java.util.Map;

public class ForEachInMap {
	
	public static void main(String[] args) {
		Map<Integer,String> forEachMap = new HashMap<>();
		forEachMap.put(1, "java");
		forEachMap.put(2, "python");
		forEachMap.put(3, "spring");
		
		forEachMap.forEach((key,value)-> System.out.println(key + "-" + value));
		
	}

}
