package Practice;

import java.util.*;

public class mostFreqchar {

	public static void main(String[] args) {
		String s="aabbAAccCCc";
		Map<Character, Integer> v=new HashMap<>();
		for(char c:s.toCharArray()) {
			v.put(c,v.getOrDefault(c,0)+1);
		}
		char c=s.charAt(0);
		int max=0;
		for(char ch:s.toCharArray()) {
			if(v.get(ch)>max) {
				max=v.get(ch);
				c=ch;
			}
		}
		System.out.println(c);
		

	}

}
