package Arrays;
import java.util.*;

public class linearsearch {
    public static void main(String[] args) {
        //Scanner sc = new Scanner(System.in);
        int[] arr = new int [10];
        for(int i= 0; i<arr.length; i++)
            arr[i] = i+1;
            System.out.println(Arrays.toString(arr));
            //System.out.println("enter key :");
            int key = 6;
            int indx = linearsearch(key, arr);
            if(indx != -1){
                System.out.println("Element found at index: " + indx);
            } else {
                System.out.println("Element not found in the array.");
            }

        
    }
    private static int linearsearch(int key, int[] arr) {
        for(int i = 0; i < arr.length; i++) 
            if(arr[i] == key) 
                return i; 
            
        
        return -1; 
    }
    
}
