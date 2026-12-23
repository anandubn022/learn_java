package associationpack;

//	one to one association

class Passport {
	String passportNo;
	public Passport(String passportNo) {
		this.passportNo = passportNo;
	}
	
	
}

class Person {
	
	String name;
	Passport passport;
	public Person(String name, Passport passport) {
		super();
		this.name = name;
		this.passport = passport;
	}
	
}

public class Main {

	public static void main(String[] args) {
		Passport passport = new Passport("123");
		Person person = new Person("akhil", passport);
		System.out.println("name " + person.name + " passport no " + person.passport.passportNo);

	}

}
