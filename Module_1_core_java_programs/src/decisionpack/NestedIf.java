package decisionpack;

public class NestedIf {

	public static void main(String[] args) {
		String userName = "admin";
		String password = "abc123";
		int otp = 1234;
		
		if (userName.equals("admin") && password.equals("abc123")) {
			System.out.println("username password auth sucess");
			System.out.println("check otp");
			if (otp == 1234) {
				System.out.println("otp valid login sucess");
			}
		} else {
			System.out.println("username password auth failed ");
		}

	}

}
