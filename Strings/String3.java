

import java.util.Arrays;
import java.util.Scanner;

//high repeating characters in a string
public class String3 {
    public static void main(String[] args) {
        
        System.out.print("Enter a string: ");
        String str = new Scanner(System.in).nextLine();
     
        char[] arr = new char[str.length()];
        for (int i = 0; i < str.length(); i++) {
            arr[i] = str.charAt(i);
        }
        int max = Integer.MIN_VALUE;

        System.out.println(Arrays.toString(arr));
        boolean[] b= new boolean[arr.length];
        char highele = ' ';

        for (int i = 0; i < arr.length; i++) {
            int cnt=0;
            if (b[i]) {
                continue; 
            }
           
            for (int j = i + 1; j < arr.length; j++) {
                if (arr[i] == arr[j]) {
                    cnt++;
                    b[j] = true;
                }
            }
            if(cnt > max) {
                    max = cnt;
                    highele = arr[i];
            }
        
            

        
        }
        System.out.println( highele + "- " + max);

        
    }
    
}
