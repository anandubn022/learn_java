package thispack;

class Product {
	void displayDetails(String name, int price, double rating) {
		System.out.println("name" + name);
		System.out.println("price " + price);
		System.out.println("rating " + rating);
		this.shoppingFrom("flipkart", "upi");
	}
	
	void shoppingFrom(String platform, String payment) {
		System.out.println("purchased from " + platform);
		System.out.println("payment done " + payment);
	}
}

public class ThisMethodChain {

	public static void main(String[] args) {
		Product pOne = new Product();
		pOne.displayDetails("toycar", 20,4.4);
		//pOne.shoppingFrom("flipkart", "upi");

	}

}
