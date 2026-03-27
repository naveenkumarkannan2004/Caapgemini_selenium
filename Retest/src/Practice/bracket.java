package Practice;

public class bracket {

	public static int check(){
		String[] str= {"()", ")(", "())(", "(()())"};
		int[] v=new int[str.length];
		for(int i=0;i<str.length;i++) {
			String t=str[i];
			int open=0;int close=0;
			for(char c:t.toCharArray()) {
				if(c=='(') {
					open++;
				}
				else {
					close++;
				}
			}
			if(open!=close) {
				return 0;
			}
			int min=0;
			int k=0;
			for(char c:t.toCharArray()) {
				if(c=='(') {
					k++;
				}
				else {
					k--;
				}
				min=Math.min(min,k);
			}
			return min>-1?1:0;
			
		}
		return 0;

	}
	public static void main(String[] args) {
		int n=check();
		System.out.println(n);
	}

}
