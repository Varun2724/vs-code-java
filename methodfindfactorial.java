import java.util.Scanner;

public class methodfindfactorial {
    static int num;
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();
        sc.close();
        System.out.println("enter a number");
    
        int fact = findFactorial(num);
             System.out.println(fact);
    
    
    }
    public static int findFactorial( int num){
        int fact = 1;
      
        for(int i = 1; i>0 ; i--){
        fact = fact * i;


    } return fact;
    }

}
