package Practice;
import java.util.*;
public class empSkill {

	public static void main(String[] args) {
		int[] skill= {1,10,5,9,9,6,7};//1 5 6 7 9 9 10
		int[] teams= {1,1,3,2};//1123
		Arrays.sort(skill);//1,5,9,9,10
		Arrays.sort(teams);//1,1,3
		int right=0;
		int left=skill.length-1;
		int v=0;
		for(int i=0;i<teams.length;i++) {
			if(teams[i]==1) {
				v+=2*skill[left--];
			}
		}
		for (int i = teams.length - 1; i >= 0; i--) {

		    if (teams[i] == 1) continue;

		    v+= skill[left--]; // max
		    

		    v += skill[right++]; // min
		    
		    right+= teams[i] - 2; // skip middle members
		}
		System.out.println(v);
		

	}

}
