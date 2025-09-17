package Arrays;


public class assesEX1 {
    public static void main(String []args){
       
    
    int [] arr = {16,17,4,3,5,2};
    int lar = Integer.MIN_VALUE;
    

    for (int i = 0; i < arr.length; i++) {
        if (arr[i] > lar) {
            lar = arr[i];
            int temp = arr[i];
            arr[i] = arr[arr.length - 1];
            arr[arr.length - 1] = temp;
           if(arr[i] > temp){
            
           }
            System.out.println(temp);
        }
    }
    }


    // for ( int ele : arr) {
    //     if (ele > lar) {
    //        int temp = lar;
    //         lar = ele;
            
    //     }
    // }
    
}
