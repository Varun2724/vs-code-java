package collections;
import java.util.*;
 //

 // Comparator Example
public class student {
    public String name;
    public long number;
    public Integer rollno;
    public String email;

     public student(String name, long number,Integer rollno, String email){

        this.name = name;
        this.number = number;
        this.rollno = rollno;
        this.email = email;
     } 

     @Override
     public String toString(){
        return "Name : "+name+ ", number : "+number+" rollno : "+rollno+", email : "+email;

     }
     public String getname(){
        return name;
     }
     public long getnumber(){
        return number;
     }
     public Integer getrollno(){
        return rollno;
     }
     public String getemail(){
        return email;
    }
    

     public static void main(String [] args){

        Arraylist<int> studentlist = new Arraylist<> ();
        studentlist.add(new student("ramesh",894561244,476,"ramesh@gmail.com"));
        studentlist.add(new student("ramesh",894561224,466,"ramesh@gmail.com"));
        studentlist.add(new student("ramesh",894561234,456,"ramesh@gmail.com"));
        studentlist.add(new student("ramesh",894561264,446,"ramesh@gmail.com"));
        studentlist.add(new student("ramesh",894561254,436,"ramesh@gmail.com"));
        


     }
    
}

