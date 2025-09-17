import java.util.Scanner;
public class Passwordprogram
{
    public static void main(String[] args) throws InterruptedException
    {
        Scanner sc = new Scanner(System.in);
        int storePass = 12345;
        int duration = 5000;
        for ( ; ; )
        {
            int attempt = 3;
            do{
                System.out.println();
                System.out.println("Enter your password");
                int userpass = sc.nextInt();
                sc.close();
                System.out.println();
                if(storePass==userpass)
                {
                    System.out.println("Phone has been Unlocked");
                    break;
                
                }else{
                    System.out.println("Wrong Password");
                    System.out.println("Attempt left- "+(attempt-1));

                }attempt--;

            }while(attempt>=1);
            System.out.println("Phone has been Disabled" +(duration/1000)+"seconds left");
            Thread.sleep(duration);
            duration *=2;

        }
    }
}