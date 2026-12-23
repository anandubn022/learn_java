package branchpack;

public class SkipVowels {

	public static void main(String[] args) {
		String inputOne = "LuminarTechnolab";
		for (int i = 0; i<inputOne.length(); i++) {
			if (inputOne.charAt(i) == 'a'||inputOne.charAt(i) == 'e'||inputOne.charAt(i) == 'i'||inputOne.charAt(i) == 'o'||inputOne.charAt(i) == 'u'||inputOne.charAt(i) == 'A'||inputOne.charAt(i) == 'E'||inputOne.charAt(i) == 'I'||inputOne.charAt(i) == 'O'||inputOne.charAt(i) == 'U') {
				continue;
			}
			System.out.print(inputOne.charAt(i));
		}

	}

}
