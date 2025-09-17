package Arrays;

public class sampleprogram4 {
    public static void main(String[] args) {
        int n =3;
        int q = 4;
        int [] distance ={50, 55, 60};
        int [] targetdistance = {60, 55, 50, 65};
        int min = Integer.MAX_VALUE;
        int [] op = solve( n, q, distance, targetdistance);
    
  
        }
    private static int solve(int n,int q,int [] distance, int [] targetdistance){
        int [] op = new int[q];
        int indx = 0;
        for(int i : targetdistance){
            int sum = 0 ;
            for(int j : distance){
                int a = i -j;
                sum += a< 0?
            }
        }
    }
    
    
}
