import java.util.Scanner;

public class binaryToDecimal {
    static int binaryToDecimal(int binary) {
        int decimal = 0;
        int base = 1;
        while (binary > 0) {
            int lastDigit = binary % 10;
            decimal += lastDigit * base;
            base *= 2;
            binary /= 10;
        }
        return decimal;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int binary = sc.nextInt();
        System.out.println(binaryToDecimal(binary));
    }
}
