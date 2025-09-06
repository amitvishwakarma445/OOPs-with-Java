package PracticeInCollege.SomePractice.java;

public class Pattern2 {
    public static void main(String[] args) {

//        System.out.println(" +\"\"\"\"\"+");
//        System.out.println("[| o o |]");
//        System.out.println(" |  ^  |");
//        System.out.println(" |  ^  |");
//        System.out.println(" +-----+");

        int a = 10, b = 11, sum = 0;

        sum = sum*10+a%10+b%10;
        System.out.println(sum);

        a=a/10;
        b=b/10;
        sum = sum*10+a%10+b%10;

    }
}
