package WeekSecond;

public class Qsn1 {

	static class Vehicle {
		public void start() {
			System.out.println("Vehicle started.");
		}
	}

	static class Car extends Vehicle {
		@Override
		public void start() {
			System.out.println("Car started.");
		}
	}

	public Qsn1() {
	}

	public static void main(String[] args) {
		Car car = new Car();
		car.start();
	}
}