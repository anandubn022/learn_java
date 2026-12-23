package abstractpack;

abstract class Bank{
	int balance;
	Bank(int balance) {
		this.balance = balance;
	}
	void show() {
		System.out.println("my bank account details");
	}
	abstract void details();
}
class SBI extends Bank{
	int accNo;
	String branch;
	public SBI(int balance, int accNo, String branch) {
		super(balance);
		this.accNo = accNo;
		this.branch = branch;
	}
	@Override
	void details() {
		System.out.println("sbi");
		System.out.println("acc no " + accNo);
		System.out.println("branch name " + branch);
		System.out.println("current balance " + balance);
	}
	
}

public class AbstractClassDemo {

	public static void main(String[] args) {
		SBI sbi = new SBI(1000, 10, "kakanad");
		sbi.show();
		sbi.details();

	}

}
