import java.util.Scanner;

public class Ifelse {
    public static void main(String[] args) {
        System.out.print("enter a number: ");
        Scanner input = new Scanner(System.in);
        int n = input.nextInt();
        if(n%2 == 0) {
            if(n>=2 && n<=5){
                System.out.print("Not Weird");
            }else if(n>=6 && n<=20){
                System.out.print("Weird");
            }else if (n>20){
                System.out.print("Not Weird");
            }
        }
        else {
            System.out.print("Weird");
        }
    }
}
