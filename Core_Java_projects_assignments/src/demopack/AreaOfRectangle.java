package demopack;

public class AreaOfRectangle {
	
	public void calculateArea (int length, int breadth) {
		System.out.println("Area " + (length*breadth));
	}

	public static void main(String[] args) {
		AreaOfRectangle area = new AreaOfRectangle();
		area.calculateArea(10, 5);
	}

}
