import java.util.Scanner;

public class ExpressionEvaluation {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int b = sc.nextInt();
        int c = sc.nextInt();
        double result = (double) (a + b) / c + (double) (a * b);
        System.out.printf("%.2f%n", result);
    }
}
