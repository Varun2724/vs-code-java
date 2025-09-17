package regex;

public class PHnovalidation {
    public static void main(String[] args) {
        String[] phoneNumbers = new String[100];
        for(String phone : phoneNumbers){
            if(phoneNumberisvalid(phone))
            System.out.println(phone + " is a valid phone number.");
            else{
                System.out.println(phone + " is not a valid phone number.");
            }
        }

       
        
    }
    public static boolean phoneNumberisvalid(String phoneNumber) {
        String regex = "^\\+?(91[ -]{1}[6-9]{1}[0-9]{9}";
        return phoneNumber.matches(regex);
    }
    
}
