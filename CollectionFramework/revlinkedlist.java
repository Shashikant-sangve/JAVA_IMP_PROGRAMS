package CollectionFramework;

import java.util.LinkedList;

public class revlinkedlist {
	public static void main(String[] args) {
		
		LinkedList<Integer> list=new LinkedList<Integer>();
		
		list.add(10);
		list.add(20);
		list.add(30);
		list.add(40);
		list.add(50);
		
		System.out.println("before reversing : "+list);
		
		for(int i=0;i<list.size()/2;i++) {
			
			int temp=list.get(i);
			
			list.set(i,list.get(list.size()-1-i));
			
			list.set(list.size()-1-i,temp);
		}
		
		
		System.out.println("after reversing : "+list);
	}

}
