class Person {
	private final String name;
	private final int age;

	Person(String name, int age) {
		this.name = name;
		this.age = age;
	}

	void displayDetails() {
		System.out.println("Name: " + name);
		System.out.println("Age: " + age);
	}
}

class Employee extends Person {
	private final int employeeId;
	private final String department;

	Employee(String name, int age, int employeeId, String department) {
		super(name, age);
		this.employeeId = employeeId;
		this.department = department;
	}

	@Override
	void displayDetails() {
		super.displayDetails();
		System.out.println("Employee ID: " + employeeId);
		System.out.println("Department: " + department);
	}
}

class Manager extends Employee {
	private final int teamSize;

	Manager(String name, int age, int employeeId, String department, int teamSize) {
		super(name, age, employeeId, department);
		this.teamSize = teamSize;
	}

	@Override
	void displayDetails() {
		super.displayDetails();
		System.out.println("Team size: " + teamSize);
	}
}

public class multilevel21 {
	public static void main(String[] args) {
		Manager manager = new Manager("Alex Morgan", 40, 1001, "Engineering", 8);
		manager.displayDetails();
	}
}
