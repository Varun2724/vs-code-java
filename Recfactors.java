import java.util.*;
class Recfactors
{	
	
	public static void main(String[] args)
	{
		int num =12;
		int fact = 1;
		System.out.println("Factors of " + num + " : ");
		factors(num,fact);

	}

	public static void factors(int num,int fact)
	{
		if(num%fact==0)

 	  		System.out.print(fact +" ");
		 fact++;
		if (fact==num)
			return;


		factors(num,fact);


	}
}
