package Arrays;

import java.util.Arrays;

public class highest {
    public static void main(String []args){
        int [] arr = {2,8,7,6,2,3,1,3,6,4,1,2,5};
        System.out.println(Arrays.toString(arr));
        
        int lar = Integer.MIN_VALUE;
        for( int ele : arr) {
            if(lar < ele) {
                lar = ele;
            }
        }
        System.out.println("highest element is : " + lar);
    }
    
}
