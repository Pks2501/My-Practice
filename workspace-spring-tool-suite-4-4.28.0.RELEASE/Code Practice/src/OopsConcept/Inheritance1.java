package OopsConcept;

public class Inheritance1 extends Inheritance {
	
	int seatHeight;

	public Inheritance1(int gear, int speed, int startHeight) {
		super(gear, speed);
		seatHeight = startHeight;
	}
	
	void setHeight(int newValue) {
		seatHeight = newValue;
	}
	
	public String toString() {
		return (super.toString() + "seat Height is " + seatHeight);
		
	}

}
