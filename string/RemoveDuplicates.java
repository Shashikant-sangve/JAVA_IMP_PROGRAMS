package string;

import java.util.LinkedHashSet;

public class RemoveDuplicates {
	public static void main(String [] args) {
		String s="daabbabac";
		LinkedHashSet<Character> set=new LinkedHashSet<Character>();
		for(int i=0;i<s.length();i++) {
			set.add(s.charAt(i));
		}
		System.out.println(set);
	}
}
