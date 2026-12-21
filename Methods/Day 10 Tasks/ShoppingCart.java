import java.util.Scanner;

public class ShoppingCart {
    static double calculateSubtotal(int[] quantity, double[] price, int n) {
        double subtotal = 0;
        for (int i = 0; i < n; i++) {
            subtotal += quantity[i] * price[i];
        }
        return subtotal;
    }
    static double calculateDiscount(double subtotal) {
        if (subtotal < 1000)
            return 0;
        else if (subtotal < 5000)
            return subtotal * 0.05;
        else
            return subtotal * 0.10;
    }
    static double calculateFinalBill(double subtotal, double discount) {
        return subtotal - discount;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] quantity = new int[n];
        double[] price = new double[n];
        for (int i = 0; i < n; i++) {
            quantity[i] = sc.nextInt();
            price[i] = sc.nextDouble();
        }
        double subtotal = calculateSubtotal(quantity, price, n);
        double discount = calculateDiscount(subtotal);
        double finalBill = calculateFinalBill(subtotal, discount);
        System.out.printf("Subtotal: %.2f\n", subtotal);
        System.out.printf("Discount: %.2f\n", discount);
        System.out.printf("Final Bill: %.2f\n", finalBill);
    }
}
