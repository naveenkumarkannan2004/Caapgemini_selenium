package Practice;

import java.util.*;

public class hash {

	public static void main(String[] args) {
		String s1="ab#b#cd#b";
		String s2="ab#cd#";
		Stack<Character> st1=new Stack<>();
		Stack<Character> st2=new Stack<>();
		for(char c:s1.toCharArray()) {
			if(c!='#') {
				st1.push(c);
			}
			else {
				if(!st1.empty()) {
					st1.pop();
				}
			}
		}
		for(char c:s2.toCharArray()) {
			if(c!='#') {
				st2.push(c);
			}
			else {
				if(!st2.empty()) {
					st2.pop();
				}
			}
		}
		
		if(st1.toString().equals(st2.toString())) {
			System.out.println(1);
		}
		else {
			System.out.println(0);
		}

		

	}

}
