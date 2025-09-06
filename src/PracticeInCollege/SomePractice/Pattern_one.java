package basics.java;

public class Pattern_one {
    public static void main(String[] args) {
        int count=1;
        for (int i = 1; i <= 4; i++) {
            for (int j = 1; j <= 4-i; j++) {
                System.out.print(" ");
            }
            for (int j = 1; j <= i; j++) {
                System.out.print((count++)+" ");
            }
            System.out.println();
        }
    }
}
