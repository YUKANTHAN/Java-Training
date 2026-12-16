import java.util.Scanner;

public class diffbetNoAndRev {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int og = n;
        int rev = 0;
        while (n > 0) {
            rev = rev * 10 + n % 10;
            n /= 10;
        }
        System.out.println(rev);
        System.out.println("Difference: " + Math.abs(rev - og));

    }
}
