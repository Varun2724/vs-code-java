import java.util.*;
class RecPalindrome
{
	static Scanner sc = new Scanner(System.in);
	public static void main(String[] args) 
	{
		int num = sc.nextInt();
		int rev = 0;
		int rem = 0;

		if(num==reverse(num,rev,rem))
		{
			System.out.println(num +"is palindrome");
		}

		else 
		{
			System.out.println(num + "is not palindrome");
		}	
		
	}

	public static  int  reverse(int num, int rev,int rem)
	{
		rem = num%10;
		rev = rev*10+rem;	
		num = num/10;

		if(num==0)
			return rev

		reverse(num,rev,rem);

		return 0;
	}

// 	public static  int Reverse(int num, int rev, int rem)
// 	{
// 		rem = num%10;
// 		rev = rev*10+rem;	
// 		num = num/10;

// 		if(num==0)
// 			return rev;

// 		return Reverse(num,rev,rem);
		
// }
}
	

	

