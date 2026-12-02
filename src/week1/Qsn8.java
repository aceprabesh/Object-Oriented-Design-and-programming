package week1;

import java.util.Scanner;

public class Qsn8 {

	public Qsn8() {
		// TODO Auto-generated constructor stub
	}

	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);

		System.out.print("Enter first integer: ");
		int a = scanner.nextInt();
		System.out.print("Enter second integer: ");
		int b = scanner.nextInt();

		System.out.println("Sum: " + (a + b));
		System.out.println("Difference: " + (a - b));
		System.out.println("Product: " + (a * b));
		System.out.println("Quotient: " + ((double) a / b));

		scanner.close();
	}

}