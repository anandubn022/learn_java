package innerclasspack;

import java.lang.reflect.Member;

public class OuterClass {
	private static int count = 10;
	boolean flag = true;
	String name;
	//	static nested class
	public static class StaticNestedClass {	
		private String course = "Java";
		void show() {
			System.out.println("name cannot access (not static) value " + count + " course " + course);
		}
		
	}
	//	member inner class
	public class MemberInnerClass {
		int x;
		String data;
		void display() {
			System.out.println("x" + x + "data" + data);
		}
	}
	
	public static void main(String[] args) {
		OuterClass outerClass = new OuterClass();
		OuterClass.StaticNestedClass staticNestedClass = new OuterClass.StaticNestedClass();
		staticNestedClass.show();
		MemberInnerClass memberInnerClass = outerClass.new MemberInnerClass();
		memberInnerClass.display();
	}
	
	
}
