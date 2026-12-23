package interfacepack;

public interface PaymentMethod {
	void checkout(double amount, String paymentApi);
}

class GooglePay implements PaymentMethod {
	@Override
	public void checkout(double amount, String paymentApi) {
		System.out.println("paid " + amount + " using google pay " + paymentApi);
		
	}
}

class CreditCard implements PaymentMethod {
	@Override
	public void checkout(double amount, String paymentApi) {
		System.out.println("paid " + amount + " using Credit Card " + paymentApi);
		
	}
}

class PhonePe implements PaymentMethod {
	@Override
	public void checkout(double amount, String paymentApi) {
		System.out.println("paid " + amount + " using PhonePe " + paymentApi);
		
	}
}

