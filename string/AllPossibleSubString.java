package string;

public class AllPossibleSubString {
	public static void main(String [] args) {
		String s="aabbabac";
		int length=0;
		String s3="";
		for(int i=0;i<s.length();i++) {
			for(int j=i+1;j<=s.length();j++) {
				String s1=s.substring(i,j);
				//if(s.substring(i,j).length()>1)
				String s2=new StringBuilder(s1).reverse().toString();
				if(s1.equals(s2) && length<s1.length()) {
					length=s1.length();
					s3=s1;
					//System.out.println(s1+"  ");
				}
				//System.out.print(s.substring(i,j)+"  ");
			}
		}
		System.out.println(s3);
	}

}
