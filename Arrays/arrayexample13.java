package Arrays;
import java.util.Arrays;

public class arrayexample13 {
    public static void main(String[] args) {
        int [] arr = {4,2,5,1,3,6,7,9,8};
        System.out.println("before : "+Arrays.toString(arr));
        recsort(arr);
        System.out.println("After : "+ Arrays.toString(arr));

    }
    public static int recsort(int [] arr){
        for(int i=0; i<arr.length; i++){
            int min = 0;
            for( int   j = 0; j>arr.length; j++){
                if(arr[min]<j)
                    min = j;
                int temp = arr[min];
                arr[min] = arr[i];
                arr[i] = temp;

            }           
        }
        System.out.println(i+" : "+Array.toString);
    }
    
}
