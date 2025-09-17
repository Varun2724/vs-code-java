
import java.util.Arrays;
// Sorting an array of strings in ascending and descending order
// using compareTo method of String class
public class String5 {
    public static void main(String[] args) {
        String [] str = {"Hello", "World", "Java", "Programming"};
        System.out.println("Original Array = " + Arrays.toString(str));
        SortAsending(str , str.length );
        System.out.println("ASC Sorted Array = " + Arrays.toString(str));
        SortDecending(str , str.length );
        System.out.println("DESC Sorted Array = " + Arrays.toString(str));

    }
    public static void SortAsending(String[] str, int len) {
        for (int i = 0; i < len - 1; i++) {
            for (int j = i + 1; j < len; j++) {
                if (str[i].compareTo(str[j]) > 0) {
                    String temp = str[i];
                    str[i] = str[j];
                    str[j] = temp;
                }
            }
        }
    }
    public static void SortDecending(String[] str, int len) {
        for (int i = 0; i < len - 1; i++) {
            for (int j = i + 1; j < len; j++) {
                if (str[i].compareTo(str[j]) < 0) {
                    String temp = str[i];
                    str[i] = str[j];
                    str[j] = temp;
                }
            }
        }
    }
}
