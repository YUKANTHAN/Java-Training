import java.util.Scanner;

public class smallestDigit {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int n = sc.nextInt();
        int smallest = 9;
        do {
            int digit = n % 10;
            if (digit < smallest)
                smallest = digit;
            n /= 10;
        } while (n > 0);
        System.out.println("Smallest Digit: " + smallest);
    }
}
