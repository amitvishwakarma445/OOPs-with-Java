package basics.java;

import java.util.Scanner;

public class greaterNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("take 5 numbers :");
        int a = sc.nextInt();
        int b = sc.nextInt();
        int c = sc.nextInt();
        int d = sc.nextInt();
        int e = sc.nextInt();
        if(a>b && a>c && a>d && a>e) System.out.println(a+" is greater number");
        else if(b>c && b>d && b>e) System.out.println(b+" is greater number");
        else if(c>d && c>e) System.out.println(c+" is greater number");
        else if(d>e) System.out.println(d+" is greater number");
        else System.out.println(e+" is greater number");

    }
}
