package string;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;

public class hashSet {
	public static void main(String[] args) {
		String [] arr = {"earth","heart","care","race","dude"};
		
		LinkedHashMap<String, ArrayList<String>> map = new LinkedHashMap<String, ArrayList<String>>();
		for(int i = 0;i<arr.length;i++) {
			char [] sort = arr[i].toCharArray();
			Arrays.sort(sort);
			String value = new String(sort);
			if(!map.containsKey(value)) {
				map.put(value, new ArrayList<String>());
				map.get(value).add(arr[i]);
			}else {
				map.get(value).add(arr[i]);
			}
		}
		System.out.println(map.values());
	}

}
