package regex;
import java.util.Scanner;
import java.util.regex.*;

 class PANno {
    // public static void main(String[] args) {
    //     String str = "GWNAB6546M";
    //     Pattern pt = Pattern.compile("^[A-Z]{5}[0-9]{4}[A-Z]{1}");
    //     Matcher mt = pt.matcher(str);

    //    if(Pattern.matches("^[A-Z]{5}[0-9]{4}[A-Z]{1}", str)) {
    //         System.out.println("Valid PAN number");
    //     } else {
    //         System.out.println("Invalid PAN number");
    //     }

        
    // }
   



    public static void main(String [] args){//GWNPP2324L
        Scanner sc = new Scanner(System.in);
        String ab = sc.nextLine();;
        Pattern pt = Pattern.compile("^[A-Z]{5}\\d{4}[A-Z]{1}$");
        Matcher mt = pt.matcher(ab);
        if(mt.matches()){
            System.out.println("valid");
        } else{
            System.out.println("invalid");
        }
    }
   


    
    


    
    
}
