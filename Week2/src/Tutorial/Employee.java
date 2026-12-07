package Tutorial;

public class Employee extends Person{

	int employeeId;
	
	public Employee(String n , int a , int id) {
		name = n;
		age = a;
		employeeId = id;
	}
	 public void display() {
		 System.out.println("The name of the employee is " + name + " whose age is " + age + " and employeeId is " + employeeId);
	 }
	
	
}
