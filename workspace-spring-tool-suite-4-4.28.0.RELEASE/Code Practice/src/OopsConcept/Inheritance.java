package OopsConcept;

public class Inheritance {
	 int gear;
	 int speed;
	 
	 public Inheritance(int gear, int speed) {
		 this.gear = gear;
		 this.speed = speed;
	}
	 
	 public void applyBrake(int decrement) {
		 speed -= decrement;	
	 }
	 
	 public void speedUp(int increment) {
		 speed += increment;
	 }
	 
	 public String toString() {
		 return ("No of gears are " + gear + "speed of bicycle is " + speed);
	 }

}
