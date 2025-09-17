public class RecprintAlphabets {
    public static void main(String[] args) {
        UpperCaseAlphabets('A');

    }
    public static void UpperCaseAlphabets(char ch){
    
    System.out.println(ch+ " ");
    ch++;
    if(ch==91)
    return;
    UpperCaseAlphabets('A');
    
    
    
}

}

