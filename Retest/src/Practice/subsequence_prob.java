package Practice;

import java.util.*;

public class subsequence_prob {

	public static void main(String[] args) {
		int[] arr= {10,9,2,5,3,7,101,18};
		Stack<Integer> v=new Stack<>();//10->9->2->2,5->2,3->2,3,7->2,3,107->2,3,7,18
		for(int i:arr) {
			if(v.empty()) {
				v.push(i);
			}
			else {
				if(v.peek()>i) {
					v.pop();
					v.push(i);
				}
				else {
					v.push(i);
				}
			}
		}
		System.out.println(v.size());
	}

}
