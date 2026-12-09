import java.util.Scanner;

public class RectangleAreaAndPerimeter {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double l = sc.nextDouble();
        double b = sc.nextDouble();
        System.out.println("Area: " + (l * b));
        System.out.println("Perimeter: " + (2 * (l + b)));
    }
}
