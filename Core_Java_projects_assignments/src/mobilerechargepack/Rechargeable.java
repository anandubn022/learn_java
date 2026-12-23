package mobilerechargepack;

public interface Rechargeable {
	void recharge();
}

class RechargePlan implements Rechargeable{
	String planName;
	double amount;
	public RechargePlan(String planName, double amount) {
		super();
		this.planName = planName;
		this.amount = amount;
	}
	void calculateFinalAmount() {
		System.out.println("Final amount is " + amount);
	}
	void displayDetails() {
		System.out.println("Plan details are");
		System.out.println("plan name " + planName);
	}
	@Override
	public void recharge() {
		System.out.println("amount entered : " + amount);
		
	}
	
}

class PrepaidPlan extends RechargePlan {
	double tax;
	double discount;
	public PrepaidPlan(String planName, double amount, double tax, double discount) {
		super(planName, amount);
		this.tax = tax;
		this.discount = discount;
	}
	@Override
	void calculateFinalAmount() {
		System.out.println("Fiinal amount is " + ((amount + tax) - (amount * discount/100)));
	}
	
}

class DataPlan extends RechargePlan {
	double tax;
	double discount;
	public DataPlan(String planName, double amount, double tax, double discount) {
		super(planName, amount);
		this.tax = tax;
		this.discount = discount;
	}
	@Override
	void calculateFinalAmount() {
		System.out.println("Fiinal amount is " + ((amount + tax) - (amount * discount/100)));
	}
}