package Arrays;
import java.util.*;

public class TechM {
    public static void main(String[] args) {
        int input1 = 5;
        int[] input2 = {90,400,20,50,8,200,60,80,10,40};
        System.out.println(Arrays.toString(input2));
        int[] op = solve(input1, input2);
        System.out.println(Arrays.toString(op));




    }
    private static int[] solve(int[] input1, int[] input2){
        int maxheight  = Integer.MIN_VALUE, pos1 = 0,
        maxweight = Integer.MIN_VALUE, pos2 = 0;

        for (int i = 0,j = 1; i<input2.length; i +=2, j+=2){
            if (maxheight < input2[i]){
                maxheight = input2[i];
                pos1 = (i + 1) / 2 +1;

            }
            if (maxweight < input2[j]){
                maxweight = input2[j];
                pos2 = (j + 1) / 2;
            }
        }
        return new int[] {pos1, pos2};
    }
    
}
