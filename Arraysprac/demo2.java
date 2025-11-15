package Arraysprac;

import java.util.Arrays;

public class demo2 {
     public static void main (String[] args){
        int [] arr = {1,2,3,4,5,6};
        System.out.println(Arrays.toString(arr));
        int i = 0;
        while(i<arr.length){
            System.out.print(arr[i] + " ");
            i++;
        }
        demo1.name hello = new demo1.name();
        hello.name = "hello";
    }
}
