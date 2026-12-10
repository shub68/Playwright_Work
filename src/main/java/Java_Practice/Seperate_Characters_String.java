package Java_Practice;

public class Seperate_Characters_String {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String name = "Shubham123";
		String letter = "";
		String digits = "";

		char[] arr = name.toCharArray();
		for (int i = 0; i < arr.length; i++) {
			if (Character.isLetter(arr[i])) {
				letter = letter + arr[i];
			} else if (Character.isDigit(arr[i])) {
				digits = digits + arr[i];
			}
		}
		System.out.println(letter);
		System.out.println(digits);
	}

}
