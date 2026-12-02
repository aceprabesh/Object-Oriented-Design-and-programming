package week1;

import java.util.Scanner;

public class Qsn4 {

	public Qsn4() {
		// TODO Auto-generated constructor stub
	}

	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);

		System.out.print("Enter side a: ");
		double a = scanner.nextDouble();
		System.out.print("Enter side b: ");
		double b = scanner.nextDouble();
		System.out.print("Enter side c: ");
		double c = scanner.nextDouble();

		double s = (a + b + c) / 2;
		double area = Math.sqrt(s * (s - a) * (s - b) * (s - c));

		System.out.println("Area of the triangle: " + area);

		scanner.close();
	}

}