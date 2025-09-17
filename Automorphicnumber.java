public class Automorphicnumber {
    public static void main(String[] args) {
        // to find automorphic number
        int num = 25;
        int div = 1;
        int count = 0;
        
         for(int i= num; i>0;i/=10)
         count++;
         for(int i = 1;i<=count;i++)
         div*=10;

         //System.out.println(count);
         int sqr = num*num;
         System.out.print(sqr==num?num+" is automorphic number":num+" is not automorphic number");



    }
    
}
