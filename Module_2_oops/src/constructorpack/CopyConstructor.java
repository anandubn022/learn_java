package constructorpack;

class Admin {
	int id;
	String name;
	public Admin(int id, String name) {
		
		this.id = id;
		this.name = name;
	}
	public Admin(Admin admin) {
		id = admin.id;
		name = admin.name;
	}
	void printData() {
		System.out.println("admin details id : " + id + " name " + name) ;
	}
	
	
}

public class CopyConstructor {

	public static void main(String[] args) {
		
		Admin admin = new Admin(1, "hr admin");
		admin.printData();
		Admin adminOne = new Admin(admin);	//copy admin into adminOne
		adminOne.printData();
	}

}
