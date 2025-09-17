
import java.util.*; 
public class reverse { 
    public static void main(String[] args) { 
        List<Integer> list1 = new ArrayList<>(Arrays.asList(1, 2, 3, 4, 5)); 
        Collections.reverse(list1); 
        System.out.println("Reversed ArrayList: " + list1); 
 
        // 2. LinkedList 
        List<String> list2 = new LinkedList<>(Arrays.asList("Java", "Python", "C", "Kotlin")); 
        Collections.reverse(list2); 
        System.out.println("Reversed LinkedList: " + list2); 
 
        // 3. Vector 
        List<Character> list3 = new Vector<>(Arrays.asList('A', 'B', 'C', 'D')); 
        Collections.reverse(list3); 
        System.out.println("Reversed Vector: " + list3); 
 
        // 4. Immutable list (throws exception) 
        try { 
            List<String> list4 = Arrays.asList("X", "Y", "Z"); // fixed-size 
            Collections.reverse(list4); // works because set() is allowed here 
            System.out.println("Reversed Arrays.asList: " + list4); 
             
            List<String> list5 = List.of("P", "Q", "R"); // truly immutable 
            Collections.reverse(list5); // will throw UnsupportedOperationException 
            System.out.println("Reversed List.of: " + list5); 
        } catch (UnsupportedOperationException e) { 
            System.out.println(" UnsupportedOperationException: cannot reverse immutable list"); 
        } 
 
        // 5. Empty list 
        List<Integer> emptyList = new ArrayList<>(); 
        Collections.reverse(emptyList); // no error 
        System.out.println("Reversed empty list: " + emptyList); 
 
        // 6. Null list 
        try { 
            List<Integer> nullList = null; 
            Collections.reverse(nullList); // throws NullPointerException 
        } catch (NullPointerException e) { 
            System.out.println(" NullPointerException: cannot reverse null list");

        } 
    } 
}

