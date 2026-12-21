package WeekSecond;

public class Qsn2 {

	static class Person {
		public void displayInfo() {
			System.out.println("Name: Alex");
		}
	}

	static class Employee extends Person {
		public void displayRole() {
			System.out.println("Role: Team Lead");
		}
	}

	static class Manager extends Employee {
		public void displayDepartment() {
			System.out.println("Department: Engineering");
		}
	}

	public Qsn2() {
	}

	public static void main(String[] args) {
		Manager manager = new Manager();
		manager.displayInfo();
		manager.displayRole();
		manager.displayDepartment();
	}
}