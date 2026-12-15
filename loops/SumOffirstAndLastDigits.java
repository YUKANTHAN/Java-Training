import java.util.Scanner;

public class SumOffirstAndLastDigits {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int sum = n % 10;
        int a = 0;
        while (n != 0) {

            a = n % 10;
            n /= 10;
        }
        sum += a;
        System.out.println(sum);
    }
}
