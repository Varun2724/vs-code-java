package inheritance;
// IBM Interview code
public class samplepro {
    public static void main(String[] args) {
        String str = "lorem"
        System.out.println(str.length());
        String op= solve(str);
        System.out.println(op);
    }
    private static String solve (String str){
        int len = str.length();
        if(isprime(len) || len<10){
            return "INVALID INPUT";

        }
        String op = "";
        for(int i = 1; i<len; i++){
            if(len%i==0){
                char ch = str.charAt(i+1)==' '?
                        str.charAt(i):str.charAt(i+1);
                        op+=ch;
            }
        }
        return op;
    }
    private static boolean isprime(int len){
        if(len<2)return false;
        for(int i =2; i<len/2; i++)
        if(len%i==0) return false;
        return true ;
    }
    
}
