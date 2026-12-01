package string;

import java.util.HashSet;

public class Panagram {
	public static void main(String [] args) {
		String s="The brown fox quick jumps over the lazy dog";
		String s1=s.toLowerCase();
		HashSet set=new HashSet();
		for(int i=0;i<s1.length();i++) {
			char ch=s1.charAt(i);
			if(Character.isAlphabetic(ch)) {
				set.add(ch);
			}
		}
		if(set.size()==26) {
			System.out.println(s+" is anagram");
			System.out.println(set);//thid is for finding the unique characters
		}else
			System.out.println(s+" is not an anagram");
	}
}
