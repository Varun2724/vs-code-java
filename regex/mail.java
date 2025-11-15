package regex;

import java.util.Scanner;
import java.util.regex.*;
import java.util.regex.Pattern;

public class mail {
    
    public static void main(String [] args){
        Scanner sc = new Scanner(System.in);
        String ab = sc.nextLine();;
        //Pattern pt = Pattern.compile("^[a-zA-Z0-9+_.-]+@[a-zA-Z0-9.-]+$");
       // Pattern pt = Pattern.compile("^\w+([.-]?\w+)*@\w+([.-]?\w+)*(\.\w{2,3})+$");
        Pattern pt = Pattern.compile("^\\w+([.-]?\\w+)*@\\w+([.-]?\\w+)*(\\.\\w{2,3})+$");

        Matcher mt = pt.matcher(ab);
        if(mt.matches()){
            System.out.println("valid");
        } else{
            System.out.println("invalid");
        }
    }
    
}
