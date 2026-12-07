package Tutorial;

abstract class Employees{
	
	String name;
	int employeeId;
	
	public Employees(String name, int employeeId) {
		this.name = name ;
		this.employeeId = employeeId;
	}
	
	abstract void calculateSalary();
	
	void getDetails() {
		System.out.println("The name of the employee is " + name + " whose employeeId is " + employeeId + ".");
		
	}
}

class FullTimeEmployee extends Employees{
	
	double monthlySalary;
	
	FullTimeEmployee(String name , int employeeId , double monthlySalary){
		super(name , employeeId);
		this.monthlySalary = monthlySalary;
	}
	
	@Override 
	void calculateSalary(){
		System.out.println("Salary: Rs " + monthlySalary);
	}
}

class PartTimeEmployee extends Employees{
	
	double hourlyWage;
	double workHour;
	
	PartTimeEmployee(String name , int employeeId , double hourlyWage , double workHour){
		super(name , employeeId);
		this.hourlyWage = hourlyWage;
		this.workHour = workHour;
	}
	
	@Override
	public void calculateSalary() {
		System.out.println("Salary: Rs " + (hourlyWage * workHour));
	}
}

public class Task9 {

	public static void main(String[] args) {
		
		FullTimeEmployee fe = new FullTimeEmployee("Babu" , 102 , 12000);
		PartTimeEmployee pe = new PartTimeEmployee("Raja" , 101 , 1200 , 24);

		fe.getDetails();
		fe.calculateSalary();
		
		pe.getDetails();
		pe.calculateSalary();
	}

}
