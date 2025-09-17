package Arrays;
import java.util.*;

public class samplepro2 {
    public static void main(String[] args) {
        int[] arr = {2,4,6,5,3,8};
        System.out.println(Arrays.toString(arr));
        //int op1 = isprime();
    
        //System.out.println(op);
        for(int i =1; i<arr.length-1;i+=2){
            if(isprime(arr[i])){
                System.out.println(arr[i]);

            }
        }

    }
    
    
    
    private static boolean isprime(int arr){
        if(arr<2)return false;
        for(int i =2; i<arr/2; i++)
        if(arr%i==0) return false;
        return true ;
    }
    
    
}
