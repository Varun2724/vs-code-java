package Arrays;
import java.util.*;

// abstract class linearsearch_Fempid implements Comparable<Employee> {
    
//     public static void main(String[] args) {
//         Employee[] employeelist = new Employee[5];
//         employeelist[0] = new Employee(1233, "ramesh", "HR", 5000);
//         employeelist[1] = new Employee(1232, "suresh", "Tester", 15000);
//         employeelist[2] = new Employee(1234, "mahesh", "Manager", 45000);
//         employeelist[3] = new Employee(1235, "ganesh", "S.Developer", 40000);
//         employeelist[4] = new Employee(1231, "rajesh", "Developer", 30000);

//         //Scanner scanner = new Scanner(System.in);
//         System.out.print("Enter employee ID to search: ");
//         int key = 1235;
        
//         int index = linearSearch(key, employeelist);
        
//         if (index != -1) {
//             System.out.println("Employee found: " + employeelist[index]);
//         } else {
//             System.out.println("Employee not found.");
//         }
//     }

//     private static int linearSearch(int key, Employee[] employees) {
//         for (int i = 0; i < employees.length; i++) {
//             if (employees[i].empid == key) {
//                 return i;
//             }
//         }
//         return -1;
//     }
    
// }
class Employee {
    int empId;
    String name;

    Employee(int empId, String name) {
        this.empId = empId;
        this.name = name;
    }

    public Employee(int i, String string, String string2, int j) {
        //TODO Auto-generated constructor stub
    }
}

public class EmployeeSearch {
    public static int linearSearch(Employee[] employees, int keyId) {
        for (int i = 0; i < employees.length; i++) {
            if (employees[i].empId == keyId) {
                return i; // Found at position i
            }
        }
        return -1; // Not found
    }

    public static void main(String[] args) {
        
        Employee[] employees = new Employee[5];
        employees[0] = new Employee(1233, "ramesh", "HR", 5000);
        employees[1] = new Employee(1232, "suresh", "Tester", 15000);
        employees[2] = new Employee(1234, "mahesh", "Manager", 45000);
        employees[3] = new Employee(1235, "ganesh", "S.Developer", 40000);
        employees[4] = new Employee(1231, "rajesh", "Developer", 30000);


        int keyId = 103; // key to search
        int position = linearSearch(employees, keyId);

        if (position != -1) {
            System.out.println("Employee with ID " + keyId + " found at position: " + position);
        } else {
            System.out.println("Employee with ID " + keyId + " not found.");
        }
    }
}
// package Arrays;
// import java.util.Arrays;

// public class EmployeeSearch implements Comparable<Employee> 
// {
   
//     public double salary;
//     public String depart;
//     public String ename;
//     public int empid;
//     {
        
//        int empid;
//        String ename;
//        String depart;
//        double salary;
//     }
//      public EmployeeSearch(int empid, String ename, String depart, double salary)
//      {
//         super();
//        this.empid =empid;
//        this.ename = ename;
//        this.depart = depart;
//        this.salary = salary;

//      }

//     @Override
//     public String toString()
//     {
//         return "Employee [empid=" + empid + ", ename=" + ename + ", depart=" + depart  + ", salary=" + salary +"]";
//     }
//     @Override
//     public int compareTo(Employee emp)
//     { 
//         return this.empid-emp.empid;
//     }



//    public class EmployeeSearchDriver {

//     // Method to perform linear search
//       public static int linearSearch(Employee[] employees, int keyId) {
//         for (int i = 0; i < employees.length; i++) {
//             if (employees[i].empid == keyId) {
//                 return i; // Return the index if found
//             }
//         }
//         return -1; // Return -1 if not found
//     }
//     public static void main(String[] args){
//      Employee [] employeelist = new Employee[5];
//         employeelist[0] =new Employee(1233, "ramesh", "HR", 5000);
//         employeelist[1] =new Employee(1232, "suresh", "Tester", 15000);
//         employeelist[2] =new Employee(1234, "mahesh", "Manager", 45000);
//         employeelist[3] =new Employee(1235, "ganesh", "S.Developer", 40000);
//         employeelist[4] =new Employee(1231, "rajesh", "Developer", 30000);

//         for (Employee employee : employeelist){
//             System.out.println(employee);
//         }
//         Arrays.sort(employeelist);
//         System.out.println("_____________________________________________");
//         for(Employee employee : employeelist){
//             System.out.println(employee);
//         }
//     }  


//  }
// }

