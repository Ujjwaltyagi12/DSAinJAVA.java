import java.lang.runtime.SwitchBootstraps;
import java.util.*;
public class Main{
    public static void main(String args[]){
        Scanner sc = new Scanner (System.in);
        System.out.print("enter a :" );

        int a = sc.nextInt();
        System.out.print("enter b :" );
        int b  =sc.nextInt();


        System.out.print("define operator");

        char operator = sc.next().charAt(0);

        switch(operator){

            case '+' : System.out.println(a+b);

            break;

            case '-' : System.out.println(a-b);
            break;

            case'*' : System.out.println(a*b);
            break;

            case'/' :  System.out.println(a/b);
            break;

        }




    }
}