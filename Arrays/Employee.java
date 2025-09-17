
package Arrays;
import java.util.Arrays;

public  class Employee implements Comparable<Employee> 
{
    {
        
       int empid;
       String ename;
       String depart;
       double salary;
    }
     public Employee(int empid, String ename, String depart, double salary)
     {
        super();
       this.empid =empid;
       this.ename = ename;
       this.depart = depart;
       this.salary = salary;

     }

    @Override
    public String toString()
    {
        return "Employee [empid=" + empid + ", ename=" + ename + ", depart=" + depart  + ", salary=" + salary +"]";
    }
    @Override
    public int compareTo(Employee emp)
    { 
        return this.empid-emp.empid;
    }

}

public class EmployeeDriver{
 public static void main(String[] args){
     Employee [] employeelist = new Employee[5];
        employeelist[0] =new Employee(1233, "ramesh", "HR", 5000);
        employeelist[1] =new Employee(1232, "suresh", "Tester", 15000);
        employeelist[2] =new Employee(1234, "mahesh", "Manager", 45000);
        employeelist[3] =new Employee(1235, "ganesh", "S.Developer", 40000);
        employeelist[4] =new Employee(1231, "rajesh", "Developer", 30000);

        for (Employee employee : employeelist){
            System.out.println(employee);
        }
        Arrays.sort(employeelist);
        System.out.println("_____________________________________________");
        for(Employee employee : employeelist){
            System.out.println(employee);
        }
    }  


}
