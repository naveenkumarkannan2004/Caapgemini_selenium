package Practice;

public class baton_bruteforce {

	public static void main(String[] args) {
		 	int friends = 4;
	        int time = 5;

	        int current = 1;
	        int direction = 1;

	        int passer = 0;
	        int receiver = 0;

	        for(int t = 1; t <= time; t++) {

	            passer = current;
	            receiver = current + direction;

	            if(receiver == friends || receiver == 1) {
	                direction *= -1;
	            }

	            current = receiver;
	        }

	        System.out.println("[" + passer + "," + receiver + "]");

	}

}
