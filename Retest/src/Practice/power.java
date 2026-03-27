package Practice;

public class power {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] arr= {3,5,4,5,2,10};
		double max=0;
		int index=0;
		for(int i=0;i<arr.length-1;i++) {
			if((Math.pow(arr[i], arr[i+1])>max)){
				max=Math.pow(arr[i],arr[i+1]);
				index=i+1;
			}
		}
		System.out.println(index);

	}

}
