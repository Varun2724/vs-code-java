
import java.util.*;

public class PerfectPanagram {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter String : ");
		String str=sc.nextLine().toLowerCase();
		
		int sum=0;
		for (char ele : str.toCharArray()) {
			sum+=ele;
		}
		System.out.println(13*('a'+'z')==sum?"true":"false");
	}

}
