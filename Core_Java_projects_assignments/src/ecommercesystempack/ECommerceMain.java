package ecommercesystempack;

import java.util.Scanner;

interface Discountable {
	void calculateDiscount();
}

interface Deliverable {
	void calculateDeliveryCharge();
}

abstract class Product {
	int productId;
	String name;
	double price;
	public Product(int productId, String name, double price) {
		super();
		this.productId = productId;
		this.name = name;
		this.price = price;
	}
	void displayDetails() {
		System.out.println("product details");
		System.out.println("id " + productId);
		System.out.println("product name " + name);
		System.out.println("price " + price);
	}
	
}

class ElectronicProduct extends Product implements Deliverable,Discountable {
	public ElectronicProduct(int productId, String name, double price) {
		super(productId, name, price);
	}
	double deliveryPrice = 0;
	double discountPrice = price;
	@Override
	void displayDetails() {
		super.displayDetails();
		System.out.println("Delivery charge " + deliveryPrice);
		System.out.println("Price after discount " + discountPrice);
		System.out.println("total price " + (deliveryPrice+discountPrice));
	}
	@Override
	public void calculateDiscount() {
		discountPrice = price - (price*0.10);
	}
	@Override
	public void calculateDeliveryCharge() {
		deliveryPrice = 0.05 * price;
	}
}

public class ECommerceMain {

	public static void main(String[] args) {
		Scanner s = new Scanner(System.in);
		while(true) {
			System.out.println("enter product id ");
			int prodId = s.nextInt();
			s.nextLine();
			System.out.println("enter product name ");
			String prodName = s.nextLine();
			System.out.println("enter product price ");
			double prodPrice = s.nextDouble();
			ElectronicProduct p = new ElectronicProduct(prodId, prodName, prodPrice);
			p.calculateDeliveryCharge();
			p.calculateDiscount();
			p.displayDetails();
			System.out.println("press 1 to exit");
			int exitCheck = s.nextInt();
			if (exitCheck == 1) {
				break;
			}
		}
		s.close();
	}

}
