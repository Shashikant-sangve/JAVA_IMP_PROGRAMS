package ArrayPrograms;


	import java.util.Arrays;
	public class minmax {
		    public static void main(String[] args) {

		        int num1 = 24;
		        int num2 = 18;

		        int gcd = 1;

		        for (int i = 1; i <= num1 && i <= num2; i++) {

		            if (num1 % i == 0 && num2 % i == 0) {
		                gcd = i;
		            }
		        }

		        System.out.println("GCD = " + gcd);
		    }
		}

