package WeekSecond;

public class Qsn7 {

	static abstract class Shape {
		abstract double area();
	}

	static class Circle extends Shape {
		private double radius;

		public Circle(double radius) {
			this.radius = radius;
		}

		@Override
		double area() {
			return Math.PI * radius * radius;
		}
	}

	static class Rectangle extends Shape {
		private double length;
		private double width;

		public Rectangle(double length, double width) {
			this.length = length;
			this.width = width;
		}

		@Override
		double area() {
			return length * width;
		}
	}

	public Qsn7() {
	}

	public static void main(String[] args) {
		Shape circle = new Circle(5);
		Shape rectangle = new Rectangle(4, 6);

		System.out.printf("Circle area: %.2f%n", circle.area());
		System.out.printf("Rectangle area: %.2f%n", rectangle.area());
	}
}