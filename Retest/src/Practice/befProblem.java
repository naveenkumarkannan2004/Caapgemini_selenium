package Practice;

public class befProblem {

	public static void main(String[] args) {
		String s="bef";
		int[] arr=new int[s.length()];
		for(int i=0;i<s.length();i++) {
			arr[i]=(s.charAt(i)-'a')/3+1;
		}
		int v=0;
		for(int i=0;i<arr.length;i++) {
			int sum=0;
			int count=0;
			for(int j=i;j<arr.length;j++) {
				sum+=arr[j];
				count++;
				if(sum%count==0) {
					v++;
				}
			}
		}
		System.out.println(v);
		

	}

}
