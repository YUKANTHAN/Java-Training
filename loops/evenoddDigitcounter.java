import java.util.Scanner;

public class evenoddDigitcounter {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int n = sc.nextInt();
        int evencount = 0;
        int oddcount = 0;
        while (n != 0) {
            if ((n % 10) % 2 == 0)
                evencount++;
            else
                oddcount++;
            n /= 10;
        }
        System.out.println("Even Digit Count: " + evencount);
        System.out.println("Odd Digit Count: " + oddcount);
    }
}
