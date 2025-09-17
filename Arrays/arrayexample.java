package Arrays;
import java.util.Arrays;
import java.util.Scanner;
// Clockwise rotation of array
class arrayexample {
    public static void main(String []args){
    Scanner sc = new Scanner(System.in);
    

    int [] arr = {1,2,3,4,5,6,7,8,9,10};
    System.out.println("Before : " + Arrays.toString(arr));
    System.out.println("Enter the no of Rotation : ");
     int rotation = sc.nextInt();
    clockwiseRotation(arr,rotation);
    System.out.println("After : " + Arrays.toString(arr));

    }
    
    public static void clockwiseRotation(int [] arr, int rotation)
    {
        for(int  i =1; i<=rotation; i++)
        {
            int temp = arr[0];
            for(int j = 1; j<arr.length; j++)
            {
                arr[j-1] = arr[j];
            }
            arr[arr.length-1] = temp;
        } 
    }
}
     
    

