package basics.java;

public class Pattern3 {
    public static void main(String[] args) {
        int n = 3;
        int num = 1;
        int sum = 1;
        for (int i = 1; i < n; i++) {
            System.out.print(num+" + ");
            num = num*10+1;
            sum += num;
        }

        System.out.print(num+" = "+sum);
    }
}
