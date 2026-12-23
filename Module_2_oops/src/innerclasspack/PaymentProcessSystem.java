package innerclasspack;

interface Payment {
	void pay(int amount);
}

public class PaymentProcessSystem {

	public static void main(String[] args) {
		Payment paymentUpi = new Payment() {
			
			@Override
			public void pay(int amount) {
				System.out.println("upi payment " + amount);
				
			}
		};
		paymentUpi.pay(10);
		Payment paymentCard = new Payment() {
			
			@Override
			public void pay(int amount) {
				System.out.println("credit card " + amount);
				
			}
		};
		paymentCard.pay(20);

	}

}
