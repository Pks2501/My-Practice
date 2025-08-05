package VeerapsPractice;

public class Programmer {
	String name;
	String language;
	int experience;
	
	
	Programmer(String name,String language,int experience){ //Initialize the above properties
		this.name = name;
		this.language = language;
		this.experience = experience;
	}
	
	void code() {
		System.out.println(name + " is coding in " + language + ".");
	}
	
	void debug() {
		System.out.println(name + "is debugging code.");
	}
	
	void showDetails() {
		System.out.println("Programmer Name :" + name);
		System.out.println("Programming Language :" + language);
		System.out.println("Experience :" + experience + "years");
	}

}
