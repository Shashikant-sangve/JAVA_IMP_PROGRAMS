package CollectionFramework;

import java.util.ArrayList;

public class sort {
	public static void main(String[] args) {
		
		ArrayList<Integer> list=new ArrayList<Integer>();
		
		list.add(10);
		list.add(30);
		list.add(20);
		list.add(40);
		list.add(5);
		
		System.out.println("before sorting "+list);
		
		for(int i=0;i<=list.size();i++) {
			
			for(int j=i+1;j<=list.size()-1;j++) {
			
			if(list.get(i)>list.get(j)) {
				int temp=list.get(i);
				    list.set(i, list.get(j));
				    list.set(j, temp);
				    
			}
		}
	}
		
		System.out.println("after sorting "+list);

}
}
