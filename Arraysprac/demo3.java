package Arraysprac;

import java.util.Arrays;

public class demo3 {
     public static void main (String[] args){
        int [] arr = {1,2,3,4,5,6};
        System.out.println(Arrays.toString(arr));
        int i = 0;
        
        do{
            System.out.print(arr[i] + " ");
            i++;
        }while(i<arr.length);
    }
}
