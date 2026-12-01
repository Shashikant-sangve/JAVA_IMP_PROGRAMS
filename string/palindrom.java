package string;

public class palindrom {
	public static void main(String [] args){
		String s="Maam";
		//String temp=s;
		String rev="";
		for(int i=s.length()-1;i>=0;i--) {
			char ch =s.charAt(i);
			rev = rev+ch;
		}
		System.out.println(s);
		System.out.println(rev);
		if(rev.equalsIgnoreCase(s)) {
			System.out.println(s+" is palindrom");
		}else {
			System.out.println(s+" is not a palindrom");
		}
		
	}

} 
