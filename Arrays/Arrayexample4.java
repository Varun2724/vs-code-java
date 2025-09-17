package Arrays;

import java.util.Arrays;
// Find missing element of array

public class Arrayexample4 {
    public static void main(String []args){
        int [] arr = {1,2,9};
        
        System.out.println(Arrays.toString(arr));

        //boolean flag = false;
        for(int  i = arr[0]; i<arr[arr.length-1]; i++){
            boolean flag = false;
            for(int ele : arr){
                if( ele == i){
                    flag = true;
                }
            }
                if (!flag){
                   // flag1 = true;
                    System.out.println(i);
                }
            
            // if(flag1){
            //     System.out.println(-1);
            // }
        }


    }


}
        

    

