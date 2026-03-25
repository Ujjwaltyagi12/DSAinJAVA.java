import java.util.*;
public class largestno{
    public static int found(int numbers[]) {
        int largest = Integer.MIN_VALUE;
        for (int i = 0; i < numbers.length; i++) {
            if (largest < numbers[i]) {
                largest = numbers[i];
            }


        }return largest;

    }
    public static void main(String args[]){
        int numbers[]={2,4,6,10,8,12};
        System.out.println(found(numbers));
    }
}

