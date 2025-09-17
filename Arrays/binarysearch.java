package Arrays;

public class binarysearch {
    public static void main(String[] args){
        int min = 0;
        int key = 5;
        int[] arr = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};
        int pos = binarysearch(arr, key);
        if(pos!= -1){
            System.out.println(key+ " found at "+ pos);

        }else{
            
            System.out.println("Element not found");

        }
    
    }
    public static int binarysearch(int[] arr, int key) {
        int min = 0;
        int max = arr.length - 1;

        while (min <= max) {
            int mid = (min + max) / 2;
            if (arr[mid] == key) {
                return mid; // Return the index if found
            } else if (arr[mid] < key) {
                min = mid + 1; // Search in the right half
            } else {
                max = mid - 1; // Search in the left half
            }
        }
        return -1; // Return -1 if not found
    }
        
}
