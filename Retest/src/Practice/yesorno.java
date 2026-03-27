package Practice;

public class yesorno {

	public static void main(String[] args) {
		String[] str1= {"ab","cd","el"};
		String[] str2= {"al","se","ef"};
		for(int i=0;i<str1.length;i++) {
			String t=str1[i];
			boolean flag=false;
			for(char c:str2[i].toCharArray()) {
				if(t.indexOf(c)!=-1) {
					System.out.println("yes");
					flag=true;
					break;
				}
			}
			if(!flag) {
				System.out.println("No");
			}
		}

	}																							

}
