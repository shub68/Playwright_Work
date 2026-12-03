package Java_Practice;

public class removeSpecialCharacters {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		String test="!@##$% selenium";
		
		String test1=test.replaceAll("[^a-zA-Z0-9]", " test");
		System.out.println(test1);

	}

}
