import java.util.*;
public class floatDoubleToInt{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter float:");
        float a = sc.nextFloat();
        System.out.print("Enter double");
        double b = sc.nextDouble();
        int c = (int)a;
        int d = (int)b;
        System.out.println("Converted float to int:");
        System.out.print(c);
    }
}