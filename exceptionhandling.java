import java.util.*;
public class exceptionhandling {
    public static void main(String[] args) {

       
       try{
        Scanner sc = new Scanner(System.in);
        
        System.out.println("Enter the number to divide by: ");
        int num = sc.nextInt();
        System.out.println("Enter the number to be divided: ");
        int num2 = sc.nextInt(); 
        int x = num/num2;
        System.out.println("The result is: " + x);
      }
     // following are the exceptions that can be caught
       catch(NullPointerException e)// to catch null pointer exception
       {
        System.out.println("Please enter a valid number.");
       }
       catch(InputMismatchException e)// to catch input mismatch exception
       {
        System.out.println("Please enter a valid number.");
       }
       catch(ArithmeticException e)// to catch arithmetic exception
       {
        System.out.println(e.getStackTrace());
        System.out.println(e);


        System.out.println("You cannot divide by zero. Please enter a valid number.");
       }
       catch(Exception e)// to catch all types of exceptions
      
       {
        System.out.println("Something went wrong");
       }
       
       
    }
}


//       Exception: This is a condition that occurs during the execution of a program that disrupts the normal flow of instructions.
//       Exception Handling: This is a mechanism to handle runtime errors, 
//                           allowing the program to continue its execution without crashing.
//       Exception Handling in Java: Java provides a robust exception handling mechanism
//                                   using try, catch, finally, throw, and throws keywords. 
       
//      following are the exceptions that can be caught
//      1.  catch(NullPointerException e)// to catch null pointer exception
//        {
//         System.out.println("Please enter a valid number.");
//        }
//      2. catch(InputMismatchException e)// to catch input mismatch exception
//        {
//         System.out.println("Please enter a valid number.");
//        }
//      3.  catch(ArithmeticException e)// to catch arithmetic exception
//        {
//         System.out.println(e.getStackTrace());
//         System.out.println(e);
//         System.out.println("You cannot divide by zero. Please enter a valid number.");
//        }
//      4.   catch(Exception e)// to catch all types of exceptions
//        {
//         System.out.println("Something went wrong");
//        }
//       Also multiple exceptions can caught in a single catch block using "pipe operator(|)"
//      5.  catch(NullPointerException | InputMismatchException e)// to catch null pointer exception and input mismatch exception
//        {
//         System.out.println("Please enter a valid number.");
//        }
       
//        IMPoRTANT KEYWORDS IN EXCEPTION HANDLING:
//       1. try: This block contains the code that may throw an exception. If an exception occurs, control is transferred to the catch block.
//       2. catch: This block is used to handle the exception thrown by the try block. It contains code to handle the specific exception type.
//       3. finally: This block is always executed, regardless of whether an exception occurred or not. It is typically used for cleanup code, such as closing resources.
//       4. throw: This keyword is used to explicitly throw an exception. It can be used to create custom exceptions.
//       5. throws: This keyword is used in method signatures to declare that a method may throw one or more exceptions. It allows the caller of the method to handle the exception.