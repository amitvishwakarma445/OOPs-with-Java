package basics.java;

import java.util.Scanner;

public class MonthAndDays {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter month's number ");
        int m = sc.nextInt();
        if(m==1) System.out.println("january -> 31 days");
        else if(m==2) System.out.println("february -> 28 days");
        else if(m==3) System.out.println("march -> 31 days");
        else if(m==4) System.out.println("april -> 30 days");
        else if(m==5) System.out.println("may -> 31 days");
        else if(m==6) System.out.println("june -> 30 days");
        else if(m==7) System.out.println("july -> 31 days");
        else if(m==8) System.out.println("august -> 31 days");
        else if(m==9) System.out.println("september -> 30 days");
        else if(m==10) System.out.println("october -> 31 days");
        else if(m==11) System.out.println("November -> 30 days");
        else if(m==12) System.out.println("december -> 31 days");
        else System.out.println("invalid month's number ");

    }
}
