import java.util.Scanner;

public class strictlyincreasingdigits {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int n = sc.nextInt();
        int prev = 10;
        boolean increasing = true;
        int temp = n;
        // collect digits
        int[] digits = new int[20];
        int count = 0;
        while (temp > 0) {
            digits[count++] = temp % 10;
            temp /= 10;
        }
        for (int i = count - 1; i > 0; i--) {
            if (digits[i] >= digits[i - 1]) {
                increasing = false;
                break;
            }
        }
        if (increasing)
            System.out.println("Increasing");
        else
            System.out.println("Not Increasing");
    }
}
