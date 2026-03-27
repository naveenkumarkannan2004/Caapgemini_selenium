package Practice;

public class zeroPairs {

	public static void main(String[] args) {
		String s="001101";//000011
		int v1=0;
		int v2=0;
		int v3=0;
		int v4=0;
		for(int i=0;i<s.length()-1;i+=2) {
			String st=s.substring(i,i+2);
			if(st.equals("00")) {
				v1++;
			}
			else if(st.equals("01")) {
				v2++;
			}
			else if(st.equals("11")) {
				v3++;
			}
			else if(st.equals("10")) {
				v4++;
			}
		}
		
		
		String m="00".repeat(v1)+"01".repeat(v2)+"11".repeat(v3)+"10".repeat(v4);
		int v=1;int max=1;
		for(int i=1;i<m.length();i++) {
			if(m.charAt(i)>=m.charAt(i-1)) {
				v++;				
			}
			else {
				v=1;
			}
			max=Math.max(max, v);
		}
		System.out.println(max);
		
	}

}
