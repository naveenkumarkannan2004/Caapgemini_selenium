package Practice;

public class ashwin_optimize {

	public static void main(String[] args) {
		String s="00110011";
		int n=s.length();
		int[] arr=new int[n];
		int k=0;
		int tot=1;
		for(int i=1;i<n;i++) {
			if(s.charAt(i)==s.charAt(i-1)) {
				tot++;
			}
			else {
				arr[k++]=tot;
				tot=1;
			}
		}
		arr[k++]=tot;
		int v=0;
		for(int i=0;i<k-1;i++) {
			v+=Math.min(arr[i],arr[i+1]);
		}
		System.out.println(v);

	}

}
