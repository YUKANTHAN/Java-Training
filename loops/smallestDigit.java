
import java.util.Scanner;

public class smallestDigit {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int digit = n;
        while (n != 0) {
            if (n % 10 < digit)
                digit = n % 10;
            n /= 10;
        }
        System.out.println("Smallest Digit: " + digit);

    }
}