package interfacepack;

public class InterfaceDemo {

	public static void main(String[] args) {
		PaymentMethod creaditCard = new CreditCard();
		PaymentMethod gpay = new GooglePay();
		PaymentMethod phonepe = new PhonePe();
		
		creaditCard.checkout(50, "credit-card-number, user-name, expiry-date, cvv");
		gpay.checkout(45, "gpay-mobile-no, bank-name, pin");
		phonepe.checkout(22, "phone-pe-mobile-no, bank-name, transaction-pin");

	}

}
