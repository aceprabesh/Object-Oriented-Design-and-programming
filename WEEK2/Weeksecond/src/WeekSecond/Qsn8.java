package WeekSecond;

public class Qsn8 {

	static abstract class Appliance {
		public void turnOn() {
			System.out.println("Appliance is turned on.");
		}

		abstract void operate();
	}

	static class WashingMachine extends Appliance {
		@Override
		void operate() {
			System.out.println("WashingMachine is washing clothes.");
		}
	}

	public Qsn8() {
	}

	public static void main(String[] args) {
		WashingMachine wm = new WashingMachine();
		wm.turnOn();
		wm.operate();
	}
}