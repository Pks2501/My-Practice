package HackerRanks;

public class BablooStringProgram {
	public static void main(String[] args) {
		String ques = "abc";
		String answer = "";
		
		for(int i=0;i<ques.length();i++) {
			char[] ch = ques.toCharArray();
			System.out.println("characters :" + ch[i]);
		}
	}

}
