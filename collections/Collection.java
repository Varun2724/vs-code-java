package collections;
import java.util.*;

public class Collection {
    int indx;

    public static void swap(List<?> list, int i, int j){
        final List l = list;
        l.set(i, l.set(j, l.get(i)));
    }

    public static int size(){
        return indx;
    }

    public static void reverse(List<?> list){
        int left = 0;
        int right = list.size()-1;
        for(int i=0; i<list.size()/2; i++){
            swap(list, left, right);
            left++;
            right--;
        }
       

    public static void main(String [] args){

        List<Integer> list = new ArrayList<>();
        list.add(10);
        list.add(20);
        list.add(30);
        list.add(40);
        list.add(50);
        System.out.println(list);
        reverse(list);
        System.out.println(list.reverse(list , 0, list.size()-1));
    }

    
}
