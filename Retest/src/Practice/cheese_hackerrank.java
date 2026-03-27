package Practice;

import java.util.*;

public class cheese_hackerrank {

	public static void main(String[] args) {
		String s="I am using HackerRank to improve programming";
		String t="am HackerRank to improve";
		String[] te=t.split(" ");
		List<String> temp=new ArrayList<>(Arrays.asList(te));
		String[] str=s.split(" ");
		List<String> v=new ArrayList<>();
		for(String st:str) {
			if(!temp.contains(st)) {
				v.add(st);
			}
		}
		System.out.println(v);

	}
}
