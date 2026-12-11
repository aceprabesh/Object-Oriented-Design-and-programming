package WeekSecond;

public class Qsn5 {

	static class Animal {
		public Animal() {
			System.out.println("Animal created");
		}
	}

	static class Dog extends Animal {
		public Dog() {
			super();
			System.out.println("Dog created");
		}
	}

	public Qsn5() {
	}

	public static void main(String[] args) {
		Dog dog = new Dog();
	}
}