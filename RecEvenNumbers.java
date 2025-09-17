public class RecEvenNumbers {
    public static void main(String[] args) {
        EvenNumber(2);

    }
    public static void EvenNumber(int num) {
        System.out.println(num);
        num+=2;
        if(num==50)
        return;
        EvenNumber(2);


        
    }
}
