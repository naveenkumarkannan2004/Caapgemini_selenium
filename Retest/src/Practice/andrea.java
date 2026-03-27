package Practice;

import java.util.*;

public class andrea {

	public static void main(String[] args) {
		List<Integer> andrea=new ArrayList<>(Arrays.asList(4, 5, 7));
		List<Integer> maria=new ArrayList<>(Arrays.asList(3, 5, 6));
		String s="Even";
		String v=check(andrea,maria,s);
		System.out.println(v);

	}
	
	public static String check(List<Integer> andrea,List<Integer> maria,String s) {
		int and=0;
		int mar=0;
		int start=s.equals("Even")?0:1;
		for(int i=start;i<andrea.size();i+=2) {
			and+=andrea.get(i)-maria.get(i);
//			mar-=andrea.get(i)-maria.get(i);
		}
		
		return and>0?"Andrea":"Maria";
		
		
		
	}

}
