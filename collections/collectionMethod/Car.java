 import java.util.*;
class state implements Comparable<Object>{

    String name;
    double area;
    int population;
    

state(String name, double area, int population){
    this.name = name;
    this.area = area;
    this.population = population;
}
 
public String toString(){
    return  "Name: "+name+" Area: "+area+" Population: "+population;
}
    @Override
    public int compareTo(Object o) {
        if (!(o instanceof state)) {
            throw new ClassCastException("Expected a state object.");
        }
        state obj = (state) o;
        if (obj.population > this.population) {
            return 1;
        } else if (obj.population < this.population) {
            return -1;
        } else {
            return 0;
        }
    }

    public int compareTo(String name){
        
        if (this.name.compareTo(name) > 0) {
            return 1;
        } else if (this.name.compareTo(name) < 0) {
            return -1;
        } else {
            return 0;
        }
    }
    public int compareTo(double area){
        if (Double.compare(this.area, area) > 0){
            return 1;
        }
        else if(Double.compare(this.area, area) < 0){
            return -1;
        }
        else{
            return 0;
        }
    }
 
    
    public static void main(String[] args) {
        state s1 = new state("California", 423967, 39538223);
        state s2 = new state("Texas", 695662, 29145505);
        state s3 = new state("Florida", 170312, 21538187);
        state s4 = new state("New York", 141297, 20201249);
        state s5 = new state("Pennsylvania", 119280, 13002700);

        ArrayList<state> state = new ArrayList<>();
        state.add(s1);
        state.add(s2);
        state.add(s3);
        state.add(s4);
        state.add(s5);

       state.stream().forEach(System.out::println);
       Collections.sort(state);
       System.out.println("After sorting based on population:");
       state.stream().forEach(System.out::println);

    
    }      
    
}

