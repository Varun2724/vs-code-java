import java.util.*;

public class SortString {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter String : ");
		String str=sc.nextLine().replaceAll(" ", "");
		System.out.println(str);
		char[]arr=sort(str.toCharArray());
		str=new String(arr);
		System.out.println(str);
		
	}

	private static char[] sort(char[] arr) {
		for (int i = 0; i < arr.length; i++) {
			for (int j = i+1; j < arr.length; j++) {
				if (arr[i]>arr[j]) {
					char temp=arr[i];
					arr[i]=arr[j];
					arr[j]=temp;
				}
			}
		}
		return arr;
	}

}