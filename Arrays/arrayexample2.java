package Arrays;

import java.util.Arrays;
import java.util.Scanner;
// Anti clockwise rotation of array

public class arrayexample2 {
    public static void main(String []args){
    Scanner sc = new Scanner(System.in);
    

    int [] arr = {1,2,3,4,5,6,7,8,9,10};
    System.out.println("Before : " + Arrays.toString(arr));
    System.out.println("Enter the no of Rotation : ");
     int rotation = sc.nextInt();
    anticlockwiseRotation(arr,rotation);
    System.out.println("After : " + Arrays.toString(arr));

    }
    public static void anticlockwiseRotation(int [] arr, int rotation)
    {
        for(int  i =1; i<=rotation; i++)
        {
            int temp = arr[arr.length-1];
            for(int j = arr.length-1; j>0; j--)
            {
              arr[j] =  arr[j-1] ;
            }
            arr[0] = temp;
        }

   
    }
    
}
