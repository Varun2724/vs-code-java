

public class reversewords {
    
    public static void main(String[] args) {
        String str = "I love my India";
        System.out.println(str);
        String op ="";

        
         System.out.println(op);
         reverseWords(str);
    } 
        
   
    static void reverseWords(String str){
        String op = "";
        for(int i = str.length() - 1; i >= 0; i--){
            op += str.charAt(i);
        }
        String[] words = op.split(" ");         
        String result = "";
        for(int i = words.length - 1; i >= 0; i--){
            result += words[i] + " ";
        }
       
        System.out.println(result);


   
    }
}
    

