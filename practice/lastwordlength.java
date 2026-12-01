package practice;

public class lastwordlength {
	public static void main(String [] args) {
	
	String s="i am a shashikant vasant gundumalla";
	String str=s.trim();
	
	int count=0;
	for(int i=str.length()-1;i>0;i--) {
		if(str.charAt(i)!=' ') {
			count++;
		}else {
			break;
		}
	}
	System.out.print(count);
}
}
