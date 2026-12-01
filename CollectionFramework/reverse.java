package CollectionFramework;

import java.util.ArrayList;

public class reverse {
	public static void main(String[] args) {
		
		ArrayList<Integer> list=new ArrayList<Integer>();
		
		list.add(10);
		list.add(20);
		list.add(30);
		list.add(40);
		list.add(50);
		
		System.out.println("before reversing : "+list);
		
		ArrayList<Integer> rev=new ArrayList<Integer>();
		
		
		for(int i=list.size()-1;i>=0;i--) {
			
			rev.add(list.get(i));
		}
		
		System.out.println("after reversing : "+rev);
		
	}

}
