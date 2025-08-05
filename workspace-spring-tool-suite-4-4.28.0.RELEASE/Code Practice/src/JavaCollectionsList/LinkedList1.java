package JavaCollectionsList;

import java.util.LinkedList;

public class LinkedList1 {
	
	public static void main(String[] args) {
		
		LinkedList<String> list1 = new LinkedList<>();
		list1.add("Google");
		list1.add("Chrome");
		list1.add("channel");
		list1.add("television");
		
		System.out.println("Lists :"  + list1);
		
		list1.removeFirst();
		System.out.println("List after Removal :" + list1);
		
		list1.removeLastOccurrence(list1);
		System.out.println("ListRemoval occ :" + list1);
		
	}

}
