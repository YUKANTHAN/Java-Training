import java.util.Scanner;

public class evenOddSumDifference {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int n = sc.nextInt();
        int evenSum = 0;
        int oddSum = 0;
        do {
            int digit = n % 10;
            if (digit % 2 == 0)
                evenSum += digit;
            else
                oddSum += digit;
            n /= 10;
        } while (n > 0);
        System.out.println("Sum of Even Digits: " + evenSum);
        System.out.println("Sum of Odd Digits: " + oddSum);
        System.out.println("Difference: " + Math.abs(evenSum - oddSum));
    }
}
