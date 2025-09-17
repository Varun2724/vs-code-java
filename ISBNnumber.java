public class ISBNnumber {
    public static void main(String[] args) {
        
         int num = 1259060977;
        
        int sum = 0;
        for(int i= num , j = 1 ; i>0; i/=10, j++)
        {
            sum+=((i%10)*j);
        }System.out.println((sum%11)==0? num +" Valid ISBN number":num+ " Invalid ISBN number");
    }      
}
