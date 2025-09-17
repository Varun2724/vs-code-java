package Arrays;
import java.util.Arrays;

public class arrayexample7 {
    public static void main(String[] args) {
        int [] arr = {10,20,30,40};
        int [][]op = new int[3][2];

        System.out.println(Arrays.toString(arr));
         for(int i =0 ; i<arr.length; i++){
            for(int j = i+1 ; j<arr.length; j++){
                for(int k =j+1 ; k<arr.length; k++){
                    if(arr[i] + arr[j] + arr[k] == 60){
                        op[0][0] = arr[i];
                              
                        System.out.println(Arrays.toString(op[0]));
                        System.out.println(Arrays.toString(op[1]));
                    }
                    

                }
            }
         }


    }
    
}
