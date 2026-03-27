package Practice;

public class ashwin_bruteforce {

	public static void main(String[] args) {
		String s="00110011";
		int n=s.length();
		int v=0;
		for(int i=0;i<n;i++) {
			for(int j=i;j<n;j++) {
				if(check(s.substring(i, j+1))) {
					v++;
				}
			}
		}
		System.out.println(v);

	}
	public static boolean check(String s) {//0
		int z=0;
		int o=0;
		int v=0;
		for(int i=0;i<s.length();i++) {//0011
			if(s.charAt(i)=='0') {
				z++;
			}
			else {
				o++;
			}
			if(i>0 && s.charAt(i)!=s.charAt(i-1)) {
				v++;
			}
		}
		return z==o && v==1;
	}

}
