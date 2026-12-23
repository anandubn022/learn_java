package innerclasspack;

class ShoppingCart{
	String customerName;
	double totalAmount;
	
	public ShoppingCart(String customerName) {
		this.customerName = customerName;
		this.totalAmount = 0;
	}
	void addItem(String itemName, double price, int quantity) {
		CartItem cartItem = new CartItem(itemName, price, quantity);
		cartItem.show();
		totalAmount += price;
	}
	class CartItem {
		String itemName;
		double price;
		int quantity;
		public CartItem(String itemName, double price, int quantity) {
			this.itemName = itemName;
			this.price = price;
			this.quantity = quantity;
		}
		void show() {
			System.out.println("name " + itemName + " price " + price + " quantity "+ quantity);
		}
		
	}
	void bill() {
		if(totalAmount > 5000) {
			totalAmount -= (totalAmount * 0.1);
		}
		System.out.println("customer " + customerName + " total amount " + totalAmount);
	}
}

public class ShoppingDemo {

	public static void main(String[] args) {
		ShoppingCart shoppingCart = new ShoppingCart("john");
		shoppingCart.addItem("phone", 11110, 1);
		shoppingCart.addItem("food", 220, 10);
		shoppingCart.bill();

	}

}
