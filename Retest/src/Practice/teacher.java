package Practice;

import java.util.Arrays;

public class teacher {

	public static void main(String[] args) {
		int m=4;
		int[] pos= {3,4,0,2};
		int n=5;
		int[] max=new int[n];
		for(int i=0;i<m;i++) {
			int p=pos[i];
			for(int j=0;j<n;j++) {
				int t=Math.abs(j-p);
				max[j]=Math.max(max[j], t);
			}
		}
		System.out.println(Arrays.toString(max));
	}

}
