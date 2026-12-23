package innerclasspack;

abstract class Sample {
	abstract void show();
	void display() {
		
	}
}

public class AnonymousUsingAbstractClass {

	public static void main(String[] args) {
		Sample sample = new Sample() {
			
			@Override
			void show() {
				
				
			}
		};
		
		sample.show();
		sample.display();

	}

}
