import java.util.Scanner;

public class reverseDifference {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int n = sc.nextInt();
        int original = n;
        int rev = 0;
        while (n > 0) {
            rev = rev * 10 + n % 10;
            n /= 10;
        }
        System.out.println("Original Number: " + original);
        System.out.println("Reversed Number: " + rev);
        System.out.println("Difference: " + Math.abs(original - rev));
    }
}
