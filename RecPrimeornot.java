import java.util.*;
class RecPrimeornot
{	static Scanner sc = new Scanner(System.in);
	public static void main(String[] args) 
	{
		int num = sc.nextInt();
		int i = 1;
		if(PrimeRc(num,i))
		{
			System.out.println(num+ "is prime");

		}
		else 
		{
			System.out.println(num + "is not prime");
		}


	}

	public static boolean PrimeRc(int num,int i)
	{
		
		i++;
		if(num<2)
			return false;
		if(num%i==0)
			return false;
		if (i==num)
			return true ;


		PrimeRc(num,i);

		return true;

	}

}