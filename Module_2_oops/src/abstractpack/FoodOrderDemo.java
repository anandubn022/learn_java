package abstractpack;

abstract class FoodItem {
	String itemName;
	int price;
	public FoodItem(String itemName, int price) {
		this.itemName = itemName;
		this.price = price;
	}
	void displayItem() {
		System.out.println("item " + itemName + " price " + price);
	}
	abstract void calculatePrepTime();
}
class Pizza extends FoodItem {
	public Pizza(String itemName, int price) {
		super(itemName, price);
	}
	@Override
	void calculatePrepTime() {
		System.out.println("preparation time 60 mins");
	}
}
class Burger extends FoodItem {
	public Burger(String itemName, int price) {
		super(itemName, price);
	}
	@Override
	void calculatePrepTime() {
		System.out.println("preparation time 30 mins");

	}
}
public class FoodOrderDemo {
	public static void main(String[] args) {
		FoodItem f1 = new Pizza("large pizza", 111);
		FoodItem f2 = new Burger("small burger", 90);
		f1.displayItem();
		f1.calculatePrepTime();
		f2.displayItem();
		f2.calculatePrepTime();
	}
}
