package encapsulationdemo;

class BankAccount {
	private double balance = 0;

	public double getBalance() {
		return balance;
	}

	public void setBalance(double balance) {
		this.balance = balance;
	}
	
	public void deposit(double amount) {
		balance += amount;
	}
	
	public void withdraw(double amount) {
		if (amount>balance) {
			System.out.println("not enough balance");
		} else {
			balance -= amount;
		}
	}
	
}

public class BankDemo {

	public static void main(String[] args) {
		BankAccount account = new BankAccount();
		account.deposit(500);
		System.out.println(account.getBalance());
		account.withdraw(200);
		System.out.println(account.getBalance());

	}

}
