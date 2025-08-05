package Practice14July;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class MoveZeroes {
	public static void main(String[] args) {
		int[] input = { 0, 1, 0, 3, 12 };
		int[] output = getMoveZeroes(input);
		for(int i : output) {
			System.out.println(i);
		}
		
	}

	private static int[] getMoveZeroes(int[] input) {
		int index = 0;
		for(int i=0;i<input.length;i++) {
			if(input[i]!=0) {
				input[index]=input[i];
				index++;
			}
			
		}
		while(index<input.length) {
			input[index]=0;
			index++;
		}
		return input;
		
		
	}

}
