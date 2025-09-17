public class Recprint1to10 {
    //static int num = 1;
    public static void main(String[] args) {
        {
            A1( 1);
        }
    }
    public static void A1( int num)
    {
        System.out.println(num+" ");
        
        if(num==11)
        return ;
        
        
        A1( num + 1);
    }
    
}
