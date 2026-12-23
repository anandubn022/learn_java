package inheritance.bank;

public class BankMain {

	public static void main(String[] args) {
		SavingsAccount accOne = new SavingsAccount(123, 10000, 2, 3);
		accOne.displayDetails();
		accOne.updateBalance();

	}

}
