package basics.java;

public class PrimeOrNot {
    public static void main(String[] args) {

        int n = 37;
        boolean flag = false;
        for (int i = 2; i < n; i++) {
            if(n%i==0){
                flag = true;
            }
        }
        if(flag) System.out.println("Not Prime No.");
        else System.out.println("Prime No.");
    }
}
