import java.util.Scanner;

public class CelsToFahren {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Celsius");
        int c = sc.nextInt();
        float f = ((float)c*(9.0f/5.0f)) + 32;
        System.out.printf("Converted to Fahrenheit: %.3f",f);
    }
}
