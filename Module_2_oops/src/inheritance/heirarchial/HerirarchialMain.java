package inheritance.heirarchial;

public class HerirarchialMain {

	public static void main(String[] args) {
		Java obj = new Java("kochi", 1234567890, "JSB fullstack", 6, "jsb sep 2026", 60000);
		obj.javaDetails();
		DataScience ds = new DataScience("tvm", 1235467890, "data science", 8, "ds july 2016", 75000);
		ds.dataScienceDetails();
	}

}
