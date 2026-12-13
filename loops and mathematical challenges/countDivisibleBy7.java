import java.util.Scanner;

public class countDivisibleBy7 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter N: ");
        int n = sc.nextInt();
        int count = 0;
        System.out.print("Numbers Divisible by 7: ");
        for (int i = 1; i <= n; i++) {
            if (i % 7 == 0) {
                System.out.print(i + " ");
                count++;
            }
        }
        System.out.println();
        System.out.println("Count: " + count);
    }
}
