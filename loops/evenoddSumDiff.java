import java.util.Scanner;

public class evenoddSumDiff {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int evensum = 0;
        int oddsum = 0;
        while (n != 0) {
            if ((n % 10) % 2 == 0)
                evensum = evensum + n % 10;
            else
                oddsum = oddsum + n % 10;
            n /= 10;
        }
        System.out.println("Sum of Even Digits: " + evensum);
        System.out.println("Sum of Odd Digits: " + oddsum);
        System.out.println("Difference: " + Math.abs(evensum - oddsum));
    }
}
