package WeekSecond;

public class Qsn4 {

	interface Flyable {
		void fly();
	}

	static class Bird implements Flyable {
		@Override
		public void fly() {
			System.out.println("Bird is flying.");
		}
	}

	static class Animal {
		public void eat() {
			System.out.println("Animal is eating.");
		}
	}

	static class Eagle extends Animal implements Flyable {
		@Override
		public void fly() {
			System.out.println("Eagle is soaring high.");
		}
	}

	public Qsn4() {
	}

	public static void main(String[] args) {
		Eagle eagle = new Eagle();
		eagle.eat();
		eagle.fly();
	}
}