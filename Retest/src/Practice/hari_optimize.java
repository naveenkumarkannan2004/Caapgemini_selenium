package Practice;

public class hari_optimize {

	public static void main(String[] args) {
		String s="10111";
		char exp='0';
		int v=0;
		for(int i=0;i<s.length();i++) {
			if(s.charAt(i)!=exp) {
				v++;
				exp=s.charAt(i);
			}
		}
		System.out.println(v);

	}

}
