package CollectionFramework;

public class Pangram{
    public static boolean isPangram(String s){
        if(s.length() < 26)
            return false;
        s = s.toLowerCase();

        for(char ch = 'a'; ch <= 'z'; ch++){
            if(!s.contains("" + ch))
                return false;
        }
        return true;
    }
    
    public static void main(String[] args){
        String s = "a quick brown fox jumps over the lazy dog";
        if(isPangram(s)==true){
        System.out.println("Pangram");
        }else
        System.out.println("Not Pangram");
    }
}
  