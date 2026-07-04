//basic calculator program using user input
import java.util.*;
public class Calculator{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int a=sc.nextInt();
        int b=sc.nextInt();
        //addition

        int sum=a+b;
        System.out.println(sum);

        //subtraction

        int sub=a-b;
        System.out.println(sub);

        //multiplication

        int mul=a*b;
        System.out.println(mul);

        //division

        int div=a/b;
        System.out.println(div);

    }
}




