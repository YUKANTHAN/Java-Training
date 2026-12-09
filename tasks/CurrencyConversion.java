import java.util.Scanner;

public class CurrencyConversion {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double usd = sc.nextDouble();
        double inr = usd * 82.73;
        System.out.printf("%.4f%n", inr);
    }
}
