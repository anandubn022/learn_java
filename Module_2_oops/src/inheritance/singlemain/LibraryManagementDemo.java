package inheritance.singlemain;

class LibraryItem {
	int itemId;
	String title;
	public LibraryItem(int itemId, String title) {
		super();
		this.itemId = itemId;
		this.title = title;
	}
}

class Book extends LibraryItem {
	String author;
	int noOfPages;
	public Book(int itemId, String title, String author, int noOfPages) {
		super(itemId, title);
		this.author = author;
		this.noOfPages = noOfPages;
	}
	void displayDetials() {
		System.out.println("book details : " );
		System.out.println("id " + itemId);
		System.out.println("name " + title);
		System.out.println("author " + author);
		System.out.println("no of pages " + noOfPages);
	}
}

public class LibraryManagementDemo {

	public static void main(String[] args) {
		Book b = new Book(2, "The Alchemist", "Paulo Coelho", 100);
		Book bTwo = new Book(4, "A Tale of Two Cities", "Charles Dickens", 200);
		b.displayDetials();
		bTwo.displayDetials();

	}

}
