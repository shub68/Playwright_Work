package Java_Practice;

import java.util.HashMap;

public class OccurnaceOfCharacters {
	
	public static void main(String arg[]) {
		String name="test";
		
		HashMap<Character, Integer> map = new HashMap<Character, Integer>();
		
		char[]arr=name.toCharArray();
		
		for(char ch:arr) {
			if(map.containsKey(ch)) {
				map.put(ch, map.get(ch)+1);
			}
			else {
				map.put(ch, 1);
			}
		}System.out.println(map);
	}

}
