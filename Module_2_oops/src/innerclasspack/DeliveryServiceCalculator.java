package innerclasspack;

interface DeliveryService {
	void calculateDeliveryCharge(int amount);
}

public class DeliveryServiceCalculator {

	public static void main(String[] args) {
		DeliveryService deliveryServiceOne = new DeliveryService() {
			
			@Override
			public void calculateDeliveryCharge(int amount) {
				if(amount >= 1000) {
					System.out.println("delivery is free");
				} else {
					System.out.println("delivery charge is 100");
				}
				
			}
		};
		deliveryServiceOne.calculateDeliveryCharge(100);
		DeliveryService deliveryServiceTwo = new DeliveryService() {
			
			@Override
			public void calculateDeliveryCharge(int amount) {
				System.out.println("delivery charge is 50");
				
			}
		};
		deliveryServiceTwo.calculateDeliveryCharge(100);

	}

}
