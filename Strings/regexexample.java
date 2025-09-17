import java.util.regex.*;

// 
public class regexexample {
    public static void main(String[] args) {
        String str = "JAVA is PL \n JAVA is HLL  \n JAva is multithreaded \n It suports WORA JAva";
        Pattern pattern = Pattern.compile("^JAVA ", Pattern.MULTILINE|Pattern.CASE_INSENSITIVE);
        Matcher matcher = pattern.matcher(str);
        System.out.println(str);
        while(matcher.find());
        {
            System.out.println(matcher.group()+": "+matcher.start()+" : "+matcher.end());

        }
       
        
    }
    
}
