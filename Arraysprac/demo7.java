package Arraysprac;

import java.util.Arrays;

public class demo7 {
    public static void main (String[] args){
        int [] [] arr= {{1,2},{3,4},{5,6},{8,9}};
        System.out.println(Arrays.deepToString(arr));
        int i = 0;
        int j = 0;
        do{
            System.out.println(arr[i][j] + " ");
            i++;
        }while(i<arr.length && j<arr[i].length);   
    }

}
