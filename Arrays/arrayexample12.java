package Arrays;
import java.util.Scanner;
//WAJP to find pallendromic

public class arrayexample12 {
     
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);

        int num = sc.nextInt();

        if (Palindrome(num)) {
            System.out.println(num + " is a palindrome number.");
        } else {
            System.out.println(num + " is not a palindrome number.");
        }	
		
	}

	public static  boolean  Palindrome(int num)
	{
		int number = num;
        int rev = 0;

        while (num != 0) {
            int rem = num % 10;
            rev = rev * 10 + rem;
            num /= 10;
        }

        return number == rev;
		
}
    
}
