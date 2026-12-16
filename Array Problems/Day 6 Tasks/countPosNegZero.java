import java.util.Scanner;

public class countPosNegZero {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int arr[] = new int[n];
        int zero = 0;
        int positive = 0;
        int negative = 0;
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        for (int i = 0; i < n; i++) {
            if (arr[i] == 0)
                zero++;
            else if (arr[i] > 0)
                positive++;
            else
                negative++;
        }
        System.out.println("Positive " + positive);
        System.out.println("Negative " + negative);
        System.out.println("Zero " + zero);
    }
}
