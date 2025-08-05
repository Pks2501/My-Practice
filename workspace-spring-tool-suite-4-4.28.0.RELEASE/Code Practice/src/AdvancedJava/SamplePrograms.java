package AdvancedJava;

public class SamplePrograms {
	
	static int i = 1111;
	 
	static {
		i = i-- - --i; //((i--)1111-- = 1110; (--i)--1110=1109 ===> 1111 - 1109 = 2); 
	}
	
	{
		i=i++ + ++i;
	}

}
