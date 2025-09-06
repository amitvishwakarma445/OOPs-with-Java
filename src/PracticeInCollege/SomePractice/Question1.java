import java.util.Scanner;

public class Question1 {
    public static void main(String[] args) {
        int[] arr = {10,5,2,1};
        System.out.print("enter amount : ");
        Scanner sc = new Scanner(System.in);
        int amt = sc.nextInt();
        int n = 4, total = 0;
        for (int i = 0; i < n; i++) {
            int noOfCoins = amt/arr[i];
            total += noOfCoins;
            System.out.println("No of Rs "+arr[i]+" Notes = "+noOfCoins);
            amt -= noOfCoins*arr[i];
        }
        System.out.println("total No of Notes = "+ total);
    }
}
