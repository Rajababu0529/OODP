package Tutorial;

class BankAccount{
	private int accountNumber;
	private double balance;
	
	public BankAccount(int a, double b) {
		accountNumber = a;
		balance = b;
	}
	
	public int getAccNumber() {
		return accountNumber;
	}
	public void setAccNumber(int accountNumber) {
		this.accountNumber = accountNumber;
	}
	
	public double getBalance() {
		return balance;
	}
	public void setBalance(double balance) {
		this.balance = balance;
	}
	
	public void deposit(double amount) {
		if(amount > 0) {
			balance += amount;
			System.out.println("Amount deposited. New balance: Rs " + balance);
		}else {
			System.out.println("Invalid amount !");
		}
	}
	
	public void withdraw(double amount) {
		if(balance >= amount) {
			balance -= amount;
			System.out.println("Amount withdrawn. New balance: Rs " + balance);
		}else {
			System.out.println("Insufficient amount to withdraw !");
		}
	}
}

public class Task1 {

	public static void main(String[] args) {
		
		BankAccount b = new BankAccount(101 , 1000);
		System.out.println(b.getAccNumber());
		System.out.println(b.getBalance());
		
		b.deposit(100);
		b.withdraw(11001);
		b.withdraw(100);
	}

}
