import java.util.Scanner;

public class RotationalString {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter String 1 : ");
		String str=sc.nextLine().toLowerCase();
		System.out.print("Enter String 2 : ");
		String str1=sc.nextLine().toLowerCase();
	
		if(rotation(str,str1))
			System.out.println("Both are Rotational String");
		else
			System.out.println("Not a Rotational String");
	}

	private static boolean rotation(String str, String str1) {
		if(str.length()!=str1.length())
			return false;
		for (int i = 0; i < str.length(); i++) {
			if(str.charAt(i)!=str1.charAt(str.length()-i-1))
				return false;
		}
		return true;
	}

}