import java.util.Scanner;

public class largestDigit {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int n = sc.nextInt();
        int largest = 0;
        do {
            int digit = n % 10;
            if (digit > largest)
                largest = digit;
            n /= 10;
        } while (n > 0);
        System.out.println("Largest Digit: " + largest);
    }
}
