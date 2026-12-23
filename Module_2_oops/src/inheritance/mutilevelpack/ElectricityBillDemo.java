package inheritance.mutilevelpack;

class Consumer {
	int consumerNo;
	String name;
	public Consumer(int consumerNo, String name) {
		super();
		this.consumerNo = consumerNo;
		this.name = name;
	}
}

class DomesticConsumer extends Consumer {
	int unitsConsumed;
	int rate;
	public DomesticConsumer(int consumerNo, String name, int unitsConsumed, int rate) {
		super(consumerNo, name);
		this.unitsConsumed = unitsConsumed;
		this.rate = rate;
	}
}

class SmartHomeConsumer extends DomesticConsumer{
	int discountPercentage;

	public SmartHomeConsumer(int consumerNo, String name, int unitsConsumed, int rate, int discountPercentage) {
		super(consumerNo, name, unitsConsumed, rate);
		this.discountPercentage = discountPercentage;
	}
	
	void calculateBill(){
		int total = rate * unitsConsumed;
		int afterDiscount = total - (total * (discountPercentage / 100));
		System.out.println("Bill is " + afterDiscount);
	}
	void displayDetails() {
		System.out.println("Consumer details");
		System.out.println("consumer no " + consumerNo);
		System.out.println("name " + name);
		System.out.println("units consumed " + unitsConsumed);
		System.out.println("rate " + rate);
		System.out.println("discount percentage " + discountPercentage);
	}
}

public class ElectricityBillDemo {

	public static void main(String[] args) {
		SmartHomeConsumer c = new SmartHomeConsumer(20, "jack", 40,30, 10);
		c.displayDetails();
		c.calculateBill();

	}

}
