
import java.util.*;
// A panagram is a sentence that contains every letter of the alphabet at least once.

public class panagram {
    public static void main(String[] args) {
        
        String str = "helo";

        panagram(str);
         if(panagram(str))
        System.out.println("panagram");
        else
        System.out.println("is not panagram");

       
         


    }

    public static boolean panagram(String str){
          char [] arr = str.toCharArray();

        for( int i = 0; i<arr.length-1;i++){
            for(int j = i+1; j<arr.length; j++){
                if(arr[i] > arr[j]){
                    char temp = arr[i];
                    arr[i] = arr[j];
                    arr[j] = temp;
                }
            }
                
            
        }
        return true;
    }
}
