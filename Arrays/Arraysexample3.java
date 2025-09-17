package Arrays;

import java.util.Arrays;
//find 

public class Arraysexample3 {
     public static void main(String []args){
        int [] arr = {1,1,0,0,1,1,1,1,0,0};
        System.out.println(Arrays.toString(arr));
        System.out.println(solve(arr));
   }
    
    public static int solve(int[] arr){
        int max = 0;
        int cnt = 0;
        for(int  i : arr){
            if(i == 1){
                cnt++;
                if(cnt>max){
                    max = cnt;
                }
                else{
                    cnt = 0;
                }
            }
            
        }
        return max;


    }
     
        
}
