import java.util.LinkedHashSet;
import java.util.Scanner;
import java.util.Set;

public class LongestSubString {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter String : ");
		String str=sc.nextLine().toLowerCase();
		
		Set<String> list=new LinkedHashSet<String>();
		
		for (int i = 0; i < str.length(); i++) {
			String s=str.charAt(i)+"";
			for (int j = i+1; j < str.length(); j++) {
				if(check(s,str.charAt(j))) {
					s+=str.charAt(j);
					list.add(s);
				}
				else {
					list.add(s);
					break;
				}
			}
		}
		
		System.out.println(list);
		int max=0;
		String str1="";
		for (String ele : list) {
			if(max<ele.length()) {
				max=ele.length();
				str1=ele;
			}
		}
		System.out.println(str1);
		
	}

	private static boolean check(String str, char ch) {
		for (char ele : str.toCharArray()) {
			if(ch==ele)return false;
		}
		return true;
	}

}