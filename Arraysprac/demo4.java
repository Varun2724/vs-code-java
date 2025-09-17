package Arraysprac;

import java.util.Arrays;

public class demo4 
{
    public static void main (String[] args){
        int [] arr = {1,2,3,4,5,6};
        System.out.println(Arrays.toString(arr));
        for(int ele : arr){
            System.out.print(ele + " ");
        }
    }
}
