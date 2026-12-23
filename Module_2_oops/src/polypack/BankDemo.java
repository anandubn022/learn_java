package polypack;

class Account {
	protected double balance;
	
	public Account(double balance) {
		this.balance = balance;
	}
	
	public void deposit(double amount) {
		balance += amount;
		System.out.println("deposited " + amount + " balance " + balance);
	}
	
	public void withdraw(double amount) {
		if(balance >= amount) {
			balance -= amount;
			System.out.println("withdraw " + amount + " balance " + balance);
		} else {
			System.out.println("insufficient balance");
		}
	}
}

class SavingsAccount extends Account {
	public SavingsAccount(double balance) {
		super(balance);
	}
}

class CurrentAccount extends Account {
	public CurrentAccount(double balance) {
		super(balance);
	}
}

class PrivilagedAccount extends Account {
	private double overdraftLimit = 5000;
	public PrivilagedAccount(double balance) {
		super(balance);
	}
	
	@Override
	public void withdraw(double amount) {
		if(balance + overdraftLimit >= amount) {
			balance -= amount;
			System.out.println("privilaged withdrawn " + amount + " balance " + balance);
		} else {
			System.out.println("overdraft limit exceded");
		}
	}
}

public class BankDemo {

	public static void main(String[] args) {
		Account acc1 = new SavingsAccount(2000);	//	upcasting
		Account acc2 = new CurrentAccount(3000);
		Account acc3 = new PrivilagedAccount(1000);
		
		System.out.println("savings account");
		acc1.withdraw(1500);	//	uses parent method
		System.out.println("current account");
		acc2.withdraw(2500);	//	uses parent method
		System.out.println("privilaged account");
		acc3.withdraw(5500);	//	uses overriden method in PrivilagedAccount
	}

}
