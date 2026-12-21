package WeekSecond;

public class Qsn6 {

	static class Vehicle {
		public void start() {
			System.out.println("Vehicle engine initialized.");
		}
	}

	static class Car extends Vehicle {
		@Override
		public void start() {
			super.start();
			System.out.println("Car started.");
		}
	}

	public Qsn6() {
	}

	public static void main(String[] args) {
		Car car = new Car();
		car.start();
	}
}