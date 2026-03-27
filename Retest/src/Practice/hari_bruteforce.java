package Practice;

public class hari_bruteforce {

	public static void main(String[] args) {
		String s="10111";
		int v=0;
		char[] c=s.toCharArray();
		for(int i=0;i<s.length();i++) {
			if(c[i]=='0') {
				continue;
			}
			else {
				v++;
				for(int j=i;j<s.length();j++) {
					if(c[j]=='0') {
						c[j]='1';
					}
					else {
						c[j]='0';
					}
				}
				
			}
		}
		System.out.println(v);

	}

}
