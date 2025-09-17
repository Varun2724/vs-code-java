public class recursion {
    static char alpha = 'a';
    public static void main(String[] args) {
        {
            A1();
        }
    }
    public static void A1()
    {
        System.out.println(alpha++);
        if(alpha=='z')
        return ;
        A1();
    }
    
}

