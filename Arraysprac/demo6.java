package Arraysprac;

import java.util.Arrays;

public class demo6 {
    public static void main (String[] args){
        int [][] arr = {{1,2},{3,4},{5,6}};
        System.out.println(Arrays.toString(arr));
        int i = 0;
        while(i<arr.length){
            for(int j=0; j<arr[i].length; j++){
                System.out.print(arr[i][j] + " ");
            }
            i++;
        }
    
    }
    
}
