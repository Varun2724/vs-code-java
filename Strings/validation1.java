
import java.util.Scanner;
import java.util.regex.Pattern;
import java.util.regex.Matcher;


public class validation1 {
    public static void main(String[] args) {
        String str = "9384u5y98t943t";
        Pattern pt = Pattern.compile("\\d+");
        Matcher mt = pt.matcher(str);

        while(mt.find()){
            System.out.println(mt.group()+" : "+mt.start()+" : "+mt.end());
        }
        
    }
    
}
