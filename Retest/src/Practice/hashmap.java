package Practice;

import java.util.*;

public class hashmap {

	public static void main(String[] args) {
		Map<String,Integer> map=new HashMap<>();
		map.put("naveen",1);
		map.put("amma",2);
		map.put("appa",3);
		map.put("vidya",4);
		for(Map.Entry<String,Integer> m:map.entrySet()) {
			System.out.println(m.getValue());
		}
		for(Map.Entry<String,Integer> m:map.entrySet()) {
			System.out.println(m.getKey());
		}
		
		for(String i:map.keySet()) {
			System.out.println(map.get(i));
		}
		
	}

}
