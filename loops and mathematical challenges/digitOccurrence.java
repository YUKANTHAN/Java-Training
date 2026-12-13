import java.util.Scanner;

public class digitOccurrence {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int n = sc.nextInt();
        System.out.print("Enter the digit to search: ");
        int digit = sc.nextInt();
        int count = 0;
        do {
            if (n % 10 == digit)
                count++;
            n /= 10;
        } while (n > 0);
        if (count == 1)
            System.out.println("Digit " + digit + " occurs 1 time.");
        else
            System.out.println("Digit " + digit + " occurs " + count + " times.");
    }
}
