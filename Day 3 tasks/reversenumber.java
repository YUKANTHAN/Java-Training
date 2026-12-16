import java.util.Scanner;

public class reversenumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int rev = 0;
        do {
            rev = rev * 10 + n % 10;
            n /= 10;
        } while (n > 0);
        System.out.println(rev);
    }
}
