import java.util.Scanner;
class login
{
    public static void main(String[] args) throws InterruptedException
    {
        Scanner sc = new Scanner(System.in);
    
        String login = "varun";
        int storePass = 12345;
        int duration = 5000;
        for ( ; ; )
        {
            int attempt = 3;
            do{
                
                System.out.println("Enter your login Id:");
                String loginId = sc.nextLine();
            
                System.out.println("Password:");
                int userpass = sc.nextInt();
                if(login==loginId &&  storePass==userpass )
                {
                    System.out.println("Welcome buddy");
                    break;
                
                }else{
                    System.out.println("Wrong loginCredentials");
                    System.out.println("Attempt left- "+(attempt-1));

                }attempt--;

            }while(attempt>=1);
            System.out.println("Login timeout" +(duration/1000)+"seconds left");
            Thread.sleep(duration);
            duration *=2;

        }
    }
}
