import java.util.Scanner;
import java.math.*;

public class disarium {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int og = n;
        int noOfDigits = 0;
        double sum = 0;
        while (og != 0) {
            noOfDigits++;
            og /= 10;
        }
        // System.out.println(noOfDigits);
        og = n;
        for (int i = noOfDigits; i > 0; i--) {
            sum = sum + Math.pow((og % 10), i);
            og /= 10;
        }
        // System.out.printf("%.0f \n", sum);
        if (n == sum)
            System.out.println("Disarium Number");
        else
            System.out.println("Not a Disarium Number");
    }
}
