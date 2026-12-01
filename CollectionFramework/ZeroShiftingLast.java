package CollectionFramework;

public class ZeroShiftingLast {
	public static void main(String[] args) {
		
		int a[]= {0,10,0,20,40,0,30,0,60};
		
		int index=0;
		
		for(int i=0;i<a.length-1;i++) {
			
			if(a[i]!=0) {
				a[index]=a[i];
				index++;
			}
		}
		while(index<a.length) {
			a[index]=0;
			index++;
		}
		for(int i=0;i<=a.length-1;i++) {
		System.out.print(a[i]+" ");
	}
	}
}
