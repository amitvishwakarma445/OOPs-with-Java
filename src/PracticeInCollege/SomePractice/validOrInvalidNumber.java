package basics.java;

import java.util.Scanner;

public class validOrInvalidNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int x = sc.nextInt();
        if(x>25) System.out.println("invalid number");
        else if(x>=1) System.out.println("valid number");
        else if(x==0) System.out.println("invalid number");
        else if (x >= -25) System.out.println("valid number");
        else System.out.println("invalid number");
    }
}
