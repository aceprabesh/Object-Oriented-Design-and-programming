package WeekSecond;

public class Qsn3 {

	static class Animal {
		public void sound() {
			System.out.println("Animal makes a sound");
		}
	}

	static class Dog extends Animal {
		@Override
		public void sound() {
			System.out.println("Bark");
		}
	}

	static class Cat extends Animal {
		@Override
		public void sound() {
			System.out.println("Meow");
		}
	}

	public Qsn3() {
	}

	public static void main(String[] args) {
		Dog dog = new Dog();
		Cat cat = new Cat();

		dog.sound();
		cat.sound();
	}
}