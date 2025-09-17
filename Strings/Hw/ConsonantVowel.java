import java.util.*;

public class ConsonantVowel {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter String : ");
		String str=sc.nextLine().replaceAll("[^A-Za-z]", "").toLowerCase();
		
		int vowel=0;
		for (char ch : str.toCharArray()) {
			if(ch=='a'||ch=='e'||ch=='i'||ch=='o'||ch=='u')
				vowel++;
		}
		System.out.println("Total Vowel : "+vowel);
		System.out.println("Total Consonant : "+(str.length()-vowel));
		
	
	}

}