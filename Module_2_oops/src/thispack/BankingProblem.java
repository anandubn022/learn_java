package thispack;

class BankAccount {
	int id;
	String name;
	double balance;
	
	public BankAccount(int id, String name, double balance) {
		this.id = id;
		this.name = name;
		this.balance = balance;
	}

	void checkBalance() {
		System.out.println("balance is " + balance);
	}
	
	void withdrawAmount(int amount) {
		balance -= amount;
		this.checkBalance();
	}
	
	void depositAmount(int amount) {
		balance += amount;
		this.checkBalance();
	}
}

public class BankingProblem {

	public static void main(String[] args) {
		// Create a BankAccount class with methods for depositing money, withdrawing money, and checking the balance. Use method chaining to perform multiple transactions in a single statement.
		BankAccount bOne = new BankAccount(1, "john", 1000);
		bOne.checkBalance();
		bOne.withdrawAmount(200);
		bOne.depositAmount(30000);

	}

}
