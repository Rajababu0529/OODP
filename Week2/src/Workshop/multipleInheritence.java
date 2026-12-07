package Workshop;

class Person{
	public void displayInfo() {
		System.out.println("I am a person.");
	}
}

class Employee extends Person{
	public void displayRole() {
		System.out.println("I am an employee.");
	}
}

class Manager extends Employee{
	public void displayDepartment() {
		System.out.println("I am a manager.");
	}
}

public class multipleInheritence {

	public static void main(String[] args) {
		
		Manager m = new Manager();
		
		m.displayInfo();
		m.displayRole();
		m.displayDepartment();

	}

}
