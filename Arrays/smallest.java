package Arrays;

import java.util.Arrays;

public class smallest {
    
     public static void main(String []args){
        int [] arr = {2,8,7,6,2,3,1,3,6,4,1,2,5};
        System.out.println(Arrays.toString(arr));
        
        int SM = Integer.MAX_VALUE;
        for( int ele : arr) {
            if(SM > ele) {
                SM = ele;
            }
        }
        System.out.println("Smallest element is : " + SM);
    }
}
