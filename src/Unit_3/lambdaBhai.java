package Unit_3;
import java.util.*;
interface Operation {
    void greatest(int a, int b);
}
public class lambdaBhai {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Operation opr = (a,b)->{
            if(a>b) System.out.println(a+" is greater than "+b);
            else System.out.println(a+" is less than "+b);
        };
        System.out.print("enter the first number : ");
        int a = sc.nextInt();
        System.out.print("enter the second number : ");
        int b = sc.nextInt();
        opr.greatest(a,b);
    }
}
