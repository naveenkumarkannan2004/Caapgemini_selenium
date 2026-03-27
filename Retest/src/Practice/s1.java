package Practice;

public class s1 {
	public static void main(String[] args) {
		String s="aaaabbccccddd";
		String v="";
		int i=0;
		while(i<s.length()){
			int t=1;
			for(int j=i+1;j<s.length();j++) {
				if(s.charAt(j)==s.charAt(j-1)) {
					t++;
				}
				else {
					break;
				}
			}
			v+=s.charAt(i);
			v+=t;
			i=i+t;
		}
		System.out.println(v);
	}

}
