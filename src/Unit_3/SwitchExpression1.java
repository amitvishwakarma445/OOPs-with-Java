package Unit_3;

import java.util.Scanner;
public class SwitchExpression1 {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter 1 to 3 ");
        String str = sc.next();
        String s =switch (str){
            case "1" -> """
                    hello bro you have entered
                    as a number 1 by system
                    best of your code
                    """;
            case "2" -> "you entered 2";
            case "3"  -> "you entered 3";
            default -> throw new IllegalStateException("enter valid nums");
        };
        System.out.println(s);
    }
}
