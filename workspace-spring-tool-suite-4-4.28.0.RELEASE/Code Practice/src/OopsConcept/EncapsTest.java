package OopsConcept;

public class EncapsTest {
	
	public static void main(String[] args) {
		 Encaps en = new Encaps();
		 en.deposit(1000);
		 System.out.println("Balance :" + en.getBankBalance());
	}

}
