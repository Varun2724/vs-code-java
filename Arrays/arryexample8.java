package Arrays;

import java.util.Arrays;

// all possible combination of array (pair of 2)
public class arryexample8 {
    
    public static void main(String[] args) {
        int [] arr = {10,20,30,40};

        System.out.println(Arrays.toString(arr));
         for(int i =0 ; i<arr.length; i++){
            for(int j = i+1 ; j<arr.length; j++){
                
                    if(arr[i] == arr[j])continue;
                       
                              
                        System.out.println(arr[i]+" : "+arr[j]);
                       
            }
            System.out.println();
                    

         }
    }
}


    

