package week1;

import java.util.Scanner;

public class Qsn7 {

	public Qsn7() {
		// TODO Auto-generated constructor stub
	}

	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);

		System.out.print("Enter principal amount: ");
		double principal = scanner.nextDouble();
		System.out.print("Enter rate of interest (%): ");
		double rate = scanner.nextDouble();
		System.out.print("Enter time period (years): ");
		double time = scanner.nextDouble();

		double interest = (principal * rate * time) / 100;

		System.out.println("Simple Interest: " + interest);

		scanner.close();
	}

}