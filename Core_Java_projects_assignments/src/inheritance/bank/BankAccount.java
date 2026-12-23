/*Bank Account

	Create a parent class BankAccount with accountNumber and balance.

	Create a child class SavingsAccount that adds interestRate.

 

Requirements:

	Display account details.

	Calculate simple interest.

	Display the updated balance after adding interest.
	*/

package inheritance.bank;

public class BankAccount {
	int accountNo;
	double balance;
	public BankAccount(int accountNo, double balance) {
		this.accountNo = accountNo;
		this.balance = balance;
	}
	void displayDetails() {
		System.out.println("account no " + accountNo + " balance " + balance);
	}
}

class SavingsAccount extends BankAccount {
	double interestRate;
	int term;
	public SavingsAccount(int accountNo, double balance, double interestRate, int term) {
		super(accountNo, balance);
		this.interestRate = interestRate;
		this.term = term;
	}
	void updateBalance() {
		balance += balance * (interestRate/100) * term;
		System.out.println("new balance " + balance);
	}
}
