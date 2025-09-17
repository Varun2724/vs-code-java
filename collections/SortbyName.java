package collections;

public class SortbyName {
    public class SortbyName implements Comparator
    <student> {

        @Override
        public int compare(Student o1,Student o2){
            return o2.getname().compareTo(o1.getname())
        }
    }
    
}
