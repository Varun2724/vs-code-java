package regex;
import java.util.Scanner;
import java.util.regex.*;

public class phoneno {
     public static void main(String [] args){
        Scanner sc = new Scanner(System.in);
        String ab = sc.nextLine();;
        Pattern pt = Pattern.compile("^\\d{5}\\s\\d{5}$");  // 95957 16046
        Matcher mt = pt.matcher(ab);
        if(mt.matches()){
            System.out.println("valid");
        } else{
            System.out.println("invalid");
        }
    }
    
}
