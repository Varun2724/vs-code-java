public class prime {
    static int num = 6;
    public static void main(String[] args) {
        
        if(isPrime()){
            System.out.println(num+" is prime");

        

        }else{
            System.out.println(num+" is not Prime");

        }
    }
    public static boolean isPrime()
    {
        if(num<2)
           return false;
           for(int i = 2;i<num;i++)
           if(num%i==0)
           return false;

        return true;
    }
}
