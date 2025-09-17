package Student_management;
// // package inheritance;

// import java.util.Scanner;

// public class StudentDriver {
//     static int indx  = 0;
//     static Student[] arr = new Student[20];
    
//     public static void main(String[] args) {
//         for(;;){
//             System.out.println("WELCOME");
//             System.out.println("1. ADD STUDENT");
//             System.out.println("2. UPDATE STUDENT");
//             System.out.println("3. ALL STUDENTS");
//             System.out.print("4.ADD Mock ");
//             System.out.println("5. LOGOUT");

//             System.out.println();
//             System.out.println("ENTER YOUR OPTION");
//             switch (new java.util.Scanner(System.in).nextInt()){
//                 case 1: {
//                     addStudent();
//                 break; 
//                 }
//                 case 2:{
//                     updateStudent();
//                     break;
//                 }
            
//             case 3:{
//                 viewAllStudents();
//                 break;
//             }
//             case 4:{
//                 addMock();
//                 break;
//             }
//             case 5:{
//                 System.exit(0);
//                 break;
//             }
//             default:{
//                 throw new IllegalArgumentException("INVALID OPTION");

//             }
//             } 

//         } 
//     }
//     private static void addMock(){
  
//     }
//     private static void viewAllStudents(){
//         System.out.println("ALL STUDENT LIST");
//         if( arr[0] == null){
//             System.out.println("NO DATA FOUND");
//             return;

//         }
//         for(Student ele:arr){
//             System.out.println(ele);

//         }
//     }
//     private static void addStudent(){
//         System.out.println("ADD STUDENT DETAILS");
//         System.out.println("Name :  ");
//         String name = new Scanner(System.in).nextLine();
//         System.out.println("Email : ");
//         String emailId = new Scanner(System.in).next();
//         System.out.println("Contact : ");
//         Long contact = new Scanner(System.in).nextLong();
//         System.out.println("Address : ");
//         Address address = addAddress();

//         Student student = new Student(name, emailId, contact, address);
//         arr[indx++] = student;

//     }
//     private static Address addAddress(){
//         System.out.println("ADDRESS DETAILS");
//         System.out.println("Area : ");
//         String area = new Scanner(System.in).nextLine();
//         System.out.println("City : ");
//         String city = new Scanner(System.in).nextLine();
//         System.out.println("State : ");
//         String state = new Scanner(System.in).nextLine();
//         System.out.println("Pincode : ");
//         int pincode = new Scanner(System.in).nextInt();
        
//         return new Address(area, city, state, pincode);
        
//     }



// }
//------------------------------


// import java.util.Scanner;

// public class StudentDriver {

//     static int index = 0;
//     static Student[] arr = new Student[20];

//     public static void main(String[] args) {
//         for (;;) {
//             System.out.println();
//             System.out.println("WELCOME ");
//             System.out.println("1. ADD STUDENT");
//             System.out.println("2. UPDATE STUDENT");
//             System.out.println("3. ALL STUDENT");
//             System.out.println("4. ADD MOCK");
//             System.out.println("5. LOGOUT");

//             System.out.println();
//             System.out.print("Enter your option : ");
//             switch (new java.util.Scanner(System.in).nextInt()) {
//                 case 1: {
//                     addStudent();
//                     break;
//                 }
                
//                  case 2:
//                     updateStudent();
//                     break;
            
//                  case 3:
//                     viewALLStudent();
//                     break;            

//                  case 4:
//                     addMock();
//                     break;

//                  case 5:
//                     System.exit(0);
//                     break;

//                  default: {
//                     throw new IllegalArgumentException("INVALID INPUT ");
//                 }
// }
//         }
// }
// private static void addMock() {
// }

// private static void viewAllStudent() {
//     System.out.println("ALL STUDENT LIST");
//     if (arr[0] == null) {
//         System.out.println("NO DATA FOUND");
//         return;
//     }

//     System.out.println("1. Mock based Subject");
//     System.out.println("2. Yop ");
//     System.out.println("3. Criteria");
//     System.out.println();
//     System.out.print("Enter an option : ");
    
//     switch (new Scanner(System.in).nextInt()) {
//         case 1: {
//             displayStudentMock();
//             break;
//         }
//         case 2: {
//             displayStudentYop();
//             break;
//         }
       
//     case 3: {
//         displayStudentCriteria();
//         break;
//     }

//     default:
//         System.out.println("INVALID OPTION");
//     }
// }
// }

// private static void displayStudentCriteria() {
   
// }

// private static void displayStudentYop() {
//     System.out.println("Enter the course : ");
//     String course = new Scanner(System.in).nextLine();
//     Student[] dup = new Student[arr.length];
//     int dupIndx = 0;
//     for (Student ele : arr)
//         if (ele == null)
//         break;
//     Education[] arrEdu = ele.getEducationDetails();
//     if (arrEdu[ele.getEduIndx()].equals(course)) {
//         dup[dupIndx++] = ele;
//     }
// }

// void sortStudentYopDesc(dup, dupIndx);
// for (Student ele : dup) {
//     if (ele == null)
//         break;
//     System.out.println(ele);
// }
        

// private static void sortStudentYopDesc(Student[] dup, int dupIndx) {
//     if (dupIndx - 1 == 0)
//         return;

//     for (int i = 0; i < dupIndx - 1; i++) {
//         for (int j = i + 1; j < dupIndx; j++) {
//              Education[] obj1 = dup[i].getEducationDetails();
//             Education[] obj2 = dup[j].getEducationDetails();
//             if (obj1[dup[i].getEduIndx()].getYop() < obj2[dup[j].getEduIndx()].getYop()) {
//                 Student temp = dup[i];
//                 dup[i] = dup[j];
//                 dup[j] = temp;
//             }
//         }
//     }
// }
// private static void displayStudentMock() {
//     System.out.println("ALL STUDENT BASED MOCK ");
//     for (Student ele : arr) {
//         if (ele == null)
//             break;
//         System.out.println(ele);
//     }
// }
// private static void updateStudent() {
// }

// private static void addStudent() {
//     System.out.println("ADD STUDENT DETAILS");
//     System.out.println();
    
//     System.out.print("Name : ");
//     String name = new Scanner(System.in).nextLine();
    
//     System.out.print("Email : ");
//     String emailId = new Scanner(System.in).next();
    
//     System.out.print("Contact : ");
//     long contact = new Scanner(System.in).nextLong();
    
//     System.out.print("Address : ");
//     Address address = addAddress();

//     Student student = new Student(name, emailId, contact, address);
//     arr[index++] = student;
// }
// private static Address addAddress() {
//     System.out.println("ADDRESS DETAILS");
//     System.out.println();

//     System.out.print("Area : ");
//     String area = new Scanner(System.in).nextLine();

//     System.out.print("City : ");
//     String city = new Scanner(System.in).nextLine();

//     System.out.print("State : ");
//     String state = new Scanner(System.in).nextLine();

//     System.out.print("Pincode : ");
//     int pincode = new Scanner(System.in).nextInt();

//     return new Address(area, city, state, pincode);
// }





//-------
import java.util.Scanner;

public class StudentDriver {

    static int index = 0;
    static Student[] arr = new Student[20];

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println();
            System.out.println("WELCOME ");
            System.out.println("1. ADD STUDENT");
            System.out.println("2. UPDATE STUDENT");
            System.out.println("3. ALL STUDENT");
            System.out.println("4. ADD MOCK");
            System.out.println("5. LOGOUT");

            System.out.print("Enter your option : ");
            int option = sc.nextInt();

            switch (option) {
                case 1:
                    addStudent();
                    break;

                case 2:
                    updateStudent();
                    break;

                case 3:
                    viewAllStudent(); // fixed method name
                    break;

                case 4:
                    addMock();
                    break;

                case 5:
                    System.exit(0);
                    break;

                default:
                    System.out.println("INVALID INPUT ");
            }
        }
    }

    private static void addMock() {
        // Placeholder for future implementation
        System.out.println("Add Mock - Not implemented yet.");
    }

    private static void updateStudent() {
        // Placeholder for future implementation
        System.out.println("Update Student - Not implemented yet.");
    }

    private static void viewAllStudent() {
        System.out.println("ALL STUDENT LIST");
        if (arr[0] == null) {
            System.out.println("NO DATA FOUND");
            return;
        }

        System.out.println("1. Mock based Subject");
        System.out.println("2. Yop ");
        System.out.println("3. Criteria");
        System.out.println();
        System.out.print("Enter an option : ");
        int opt = new Scanner(System.in).nextInt();

        switch (opt) {
            case 1:
                displayStudentMock();
                break;

            case 2:
                displayStudentYop();
                break;

            case 3:
                displayStudentCriteria();
                break;

            default:
                System.out.println("INVALID OPTION");
        }
    }

    private static void displayStudentMock() {
        System.out.println("ALL STUDENT BASED MOCK ");
        for (Student ele : arr) {
            if (ele == null)
                break;
            System.out.println(ele);
        }
    }

    private static void displayStudentYop() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the course : ");
        String course = sc.nextLine();

        Student[] dup = new Student[arr.length];
        int dupIndx = 0;

        for (Student ele : arr) {
            if (ele == null)
                break;

            Education[] arrEdu = ele.getEducationDetails();
            int idx = ele.getEduIndx();

            for (int i = 0; i < idx; i++) {
                if (arrEdu[i].getCourse().equalsIgnoreCase(course)) {
                    dup[dupIndx++] = ele;
                    break;
                }
            }
        }

        sortStudentYopDesc(dup, dupIndx);

        for (Student ele : dup) {
            if (ele == null)
                break;
            System.out.println(ele);
        }
    }

    private static void sortStudentYopDesc(Student[] dup, int dupIndx) {
        if (dupIndx - 1 == 0)
            return;

        for (int i = 0; i < dupIndx - 1; i++) {
            for (int j = i + 1; j < dupIndx; j++) {
                Education[] obj1 = dup[i].getEducationDetails();
                Education[] obj2 = dup[j].getEducationDetails();

                if (obj1[dup[i].getEduIndx() - 1].getYop() < obj2[dup[j].getEduIndx() - 1].getYop()) {
                    Student temp = dup[i];
                    dup[i] = dup[j];
                    dup[j] = temp;
                }
            }
        }
    }

    private static void displayStudentCriteria() {
        // Placeholder for future logic
        System.out.println("Display Student Criteria - Not implemented yet.");
    }

    private static void addStudent() {
        Scanner sc = new Scanner(System.in);
        System.out.println("ADD STUDENT DETAILS");

        System.out.print("Name : ");
        String name = sc.nextLine();

        System.out.print("Email : ");
        String emailId = sc.next();

        System.out.print("Contact : ");
        long contact = sc.nextLong();
        sc.nextLine(); // consume newline

        System.out.print("Address : \n");
        Address address = addAddress(sc);

        Student student = new Student(name, emailId, contact, address);
        arr[index++] = student;
    }

    private static Address addAddress(Scanner sc) {
        System.out.println("ADDRESS DETAILS");

        System.out.print("Area : ");
        String area = sc.nextLine();

        System.out.print("City : ");
        String city = sc.nextLine();

        System.out.print("State : ");
        String state = sc.nextLine();

        System.out.print("Pincode : ");
        int pincode = sc.nextInt();

        return new Address(area, city, state, pincode);
    }
}
