package Arrays;
import java.util.Arrays;

public class leastRepeat {

     public static void main(String []args){
        int [] arr = {2,8,7,6,2,3,1,3,6,4,1,2,5};
        System.out.println(Arrays.toString(arr));
        boolean [] b = new boolean[arr.length];
        int min = Integer.MAX_VALUE;
        int leastEle  = 0;

        for(int i = 0; i < arr.length; i++) {
            if(b[i] ) {
                continue; 
            }
            
            int cnt = 0;
            for(int j = 0; j < arr.length; j++) {
                
                
                if(arr[i] == arr[j] && b[j] == false) {
                    cnt++;
                     b[j] = true;              
                }
            }  
            if(min > cnt ) {
                    min = cnt;
                    leastEle = arr[i];
            }
        } 
        System.out.println("Element: " + leastEle + " Count: " + min);     
    }   
    
}
