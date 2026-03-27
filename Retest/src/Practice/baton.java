package Practice;

public class baton {

	public static void main(String[] args) {
		int receiver=0;
		int passer=0;
		int friends=4;
		int time=6;
		int cycle=2*(friends-1);
		int pos=time%cycle;
		if(pos==0)
			pos=cycle;
		if(pos<=friends-1) {
			receiver=1+pos;
			passer=receiver-1;
		}
		else {
			receiver=friends-(pos-(friends-1));
			passer=receiver+1;
		}
		
		System.out.println(passer);
		System.out.println(receiver);

	}

}
