
import java.util.Scanner;

public class DigitOccurrence {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int digit = sc.nextInt();
        int count = 0;
        while (n != 0) {
            if (n % 10 == digit)
                count++;
            n /= 10;
        }
        System.out.println("Digit " + digit + " occurs " + count + " times");

    }
}