import java.util.Scanner;

public class evenOddDigitCount {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int n = sc.nextInt();
        int evenCount = 0;
        int oddCount = 0;
        do {
            int digit = n % 10;
            if (digit % 2 == 0)
                evenCount++;
            else
                oddCount++;
            n /= 10;
        } while (n > 0);
        System.out.println("Even Digit Count: " + evenCount);
        System.out.println("Odd Digit Count: " + oddCount);
    }
}
