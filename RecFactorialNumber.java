import java.util.*;
public class RecFactorialNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();
        sc.close();
        int fact = 1;
        int op =  findFactorial(num,  fact);
        System.out.println(op);
    }
    public static int findFactorial(int num, int fact) {
        fact = fact * num;
        num--;
        if(num==1)
           return fact ; 
        findFactorial(num,   fact);

        return 0;

    }  


   
}
