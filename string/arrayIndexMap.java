package string;

import java.util.*;

public class arrayIndexMap {
	public static void main(String[] args) {

		int[] arr = { 1, 2, 3, 4, 1, 2, 1, 4, 3, 2, 3, 2, 1 };

		HashMap<Integer, ArrayList<Integer>> map = new HashMap<>();

		for (int i = 0; i < arr.length; i++) {

			if (!map.containsKey(arr[i])) {
				map.put(arr[i], new ArrayList<Integer>());
			}

			map.get(arr[i]).add(i);
		}

		System.out.println(map);
	}
}