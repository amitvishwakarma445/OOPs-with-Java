package Unit_3;
import java.util.*;
interface FuctionalInterface{
    void operation(int a, int b);
//    int operation(int a, int b);
}

public class LambdaExpression {
    public static void main(String[] args) {

//        FuctionalInterface f2 = (a,b) -> System.out.println("mul = "+(a*b));
//        FuctionalInterface f3 = (a,b) -> System.out.println("sum = "+(a+b));
//        f3.operation(3,5);
//        f2.operation(3,5);
        FuctionalInterface f2 = (a,b) -> System.out.println("mul = "+(a+b));
        FuctionalInterface f3 = (a,b) -> System.out.println("mul = "+(a*b));
        f2.operation(3,5);
        f3.operation(3,5);
    }
}
