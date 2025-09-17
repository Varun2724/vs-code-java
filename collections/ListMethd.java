package collections;
import java.util.*;


public class ListMethd {

    public static void main(String[] args) {
        // List <Integer> list = new ArrayList<>();
  
        // list.add(10);
        // list.add(20);
        // list.add(30);
        // list.add(40);
        // list.add(50);
        // list.add(60);
        // list.add(3);

        // System.out.println(list);

        Collection <Integer> colln = new ArrayList<>();
        colln.add(10);
        colln.add(20);
        colln.add(30);
        colln.add(40);
        System.out.println(colln);
        Collection <Integer> colln2 = new ArrayList<>();


        

        // list.addAll(2,colln);

        // list.add(2, 30);
        // list.remove(10);
        // list.get(3);
        // list.set(3,80);
        // list.indexOf(colln);
        // list.lastIndexOf(colln);
        // list.subList(1,3);

        // System.out.println(colln);
        colln2.addAll(colln);
        colln2.remove(20);
        colln2.contains(80);
        colln2.isEmpty();
        

        System.out.println(colln2);









    }
    
}
