package numbers;

public class pallindrom {
	public static void main(String [] args) {
		int num = 1221;
		int temp = num;
		int rev = 0;
		while(num>0) {
			int d=num%10;
			rev = rev*10+d;
			num=num/10;
		}
		if(rev==temp) {
		System.out.println(temp+" is a pallindrom");
	}else {
		System.out.println(temp+" is not a pallindrom");
	}

}
}
