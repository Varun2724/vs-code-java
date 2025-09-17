
import java.util.*;

public class String6 {
    public static void main(String[] args) {
        
        String [] str = {"apple", "banana", "cherry", "date", "apple"};
        System.out.println("Original Array = " + Arrays.toString(str));
        // for (int i = 0; i < str.length(); i++) {
        //     arr[i] = str.charAt(i);
        // }

       // System.out.println(Arrays.toString(arr));
        boolean[] b= new boolean[str.length];
        

        for (int i = 0; i < str.length; i++) {
            int cnt=0;
            if (b[i]) {
                continue; 
            }
           
            for (int j = i + 1; j < str.length; j++) {
                if (str[i] == str[j]) {
                    cnt++;
                    b[j] = true;
                }
            }
           
            if(cnt > 0){
                System.out.println(str[i] );
            }
        }
        
    }
    
}
