package AdvancedJava;

public class SamplePrograms2 extends SamplePrograms{
	 
	static {
		i = --i - i--; //((--i)--2 = 1 -,(i--)1-- = 0 ==> now -1)
	}
	
	{
		i=++i + i++; //()
	}

}
