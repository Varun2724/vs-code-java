import java.util.Scanner;
public class emirpnumber {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        System.out.println("Enter the number");
        String num = sc.next();
        boolean flag = true;    
        if(num<=2)
        {
            //num = 2;
            flag = false;

        } while(flag){
            for(int i=2; i<  num; i++){
                if(num%i==0)
                num++
                   
                
            }
        }
    }
    
}
