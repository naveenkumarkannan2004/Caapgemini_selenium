package Practice;

public class strictlyinc {

	public static void main(String[] args) {
		int[] arr= {5,4,3,2,1};
		int v=0;
		int n=arr.length;
		for(int i=1;i<n;i++) {
		while(arr[i-1]>arr[i]) {
			arr[i]+=i+1;
			v++;
		}
		}
		System.out.println(v);

	}

}
