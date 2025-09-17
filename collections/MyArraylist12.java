package collections;
import java.util.*;

class MyArraylist12<E> {
    static final int DEFAULT_CAPACITY = 10;
    E [] arr ; 
    public MyArraylist12(){
        this(DEFAULT_CAPACITY);

    }
    public MyArraylist12(int capacity){
        arr = (E[]) new Object[capacity];
    }
    @Override
    public String toString(){
        return"[]";

    }  
}
class MyArraylistDriver{
    public static void main(String[] args){
        MyArraylist12<Integer> list1 = new MyArraylist12<>();
        System.out.println(list1);

        for (Integer ele : list1){

        }
        MyArraylist12<Integer> list2 = new MyArraylist12<>();
        System.out.println(list2);
    }

}
