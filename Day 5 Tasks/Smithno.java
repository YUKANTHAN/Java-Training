import java.util.Scanner;

public class Smithno {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int og = n;
        int noOfDigits = 0;
        int sumOfDigits = 0;
        int sumOfDigitsOfFactors = 0;
        while (og != 0) {
            sumOfDigits += og % 10;
            og /= 10;
        }
        og = n;
        System.out.println(sumOfDigits);
        // System.out.println("Step1");
        int i = 2;
        int factor = 0;
        while (og != 1) {
            // System.out.println("Step2");

            if (og % i == 0) {
                og /= i;
                factor = i;
                // System.out.println("Step3");
                while (factor != 0) {
                    sumOfDigitsOfFactors += factor % 10;
                    factor /= 10;
                }
            } else
                i++;

        }
        // System.out.println("Step4");
        System.out.println(sumOfDigitsOfFactors);
        if (sumOfDigits == sumOfDigitsOfFactors)
            System.out.println("Smith Number");
        else
            System.out.println("Not a Smith Number");
    }
}
