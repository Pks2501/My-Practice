package JavaInterviewPractice;

public class ReverseString {
	
	public static void main(String[] args) {
		
		String st = "Interview";
		int z = st.length()-1;
		System.out.println("String length :" + z);
		String reversed = "";
		
		for(int i=st.length()-1;i>=0;i--) {
			//reversed += st.charAt(i);
			System.out.println("Before Loop :" + reversed);
			reversed = reversed + st.charAt(i);
			System.out.println("Loop Reversed :" + reversed);
			
		}
		System.out.println("Reversed String :" + reversed);
	}
	


}
