import java.util.Scanner;

public class FahrenToCels {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Fahrenheit:");
        float f = sc.nextFloat();
        float c = (5.0f/9.0f)*(f-32);
        System.out.printf("Converted to Celsius:%.3f", c);
    }
}  