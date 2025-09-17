package Arrays;

import java.util.Arrays;

public class HighRepea {
    public static void main(String []args){
        int [] arr = {2,8,7,6,2,3,1,3,6,4,1,2,5};
        System.out.println(Arrays.toString(arr));
        boolean [] b = new boolean[arr.length];
        int max = Integer.MIN_VALUE;
        int highEle  = 0;

        for(int i = 0; i < arr.length; i++) {
            if(b[i] ) {
                continue; 
            }
            
            int cnt = 1;
            for(int j = 0; j < arr.length; j++) {
                
                
                if(arr[i] == arr[j] && b[j] == false) {
                    cnt++;
                     b[j] = true; 

                }
                
            } 
            if(cnt > max) {
                    max = cnt;
                    highEle = arr[i];
            } 
            if (arr[i] == arr[j] && b[j] == false) {
                System.out.println(arr[i] + " - " + cnt);

                
            }  
            

        } 
        System.out.println("Element: " + highEle + " Count: " + max);       
    }       
}  

