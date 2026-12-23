package encapsulationdemo;

class ATM{
	private int pin;
	private double balance = 0;
	private int failedAttempts = 0;

	public void setPin(int pin) {
		this.pin = pin;
	}

	public double getBalance() {
		return balance;
	}

	public void setBalance(double balance) {
		this.balance = balance;
	}

	public int getFailedAttempts() {
		return failedAttempts;
	}

	public void setFailedAttempts(int failedAttempts) {
		this.failedAttempts = failedAttempts;
	}
	
	void deposit(int amount, int pin) {
		if (this.pin == pin && failedAttempts < 3) {
			balance += amount;
		} else {
			if (this.pin != pin) {
				System.out.println("wrong pin");
			} else {
				System.out.println("account lock");
			}
			failedAttempts++;
		}
	}
	
	void withdraw (int amount, int pin) {
		if (this.pin == pin && failedAttempts < 3) {
			if(amount > balance) {
				balance -= amount;
			} else {
				System.out.println("not enough balance");
			}
		} else {
			if (this.pin != pin) {
				System.out.println("wrong pin");
			} else {
				System.out.println("account lock");
			}
			failedAttempts++;
		}
	}
}

public class ATMDemo {

	public static void main(String[] args) {
		ATM atm = new ATM();
		atm.setPin(1234);
		atm.deposit(10000, 1234);
		System.out.println(atm.getBalance());
		atm.withdraw(1000, 1230);
		System.out.println(atm.getBalance());
	}

}
