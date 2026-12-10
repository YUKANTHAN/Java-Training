import java.util.Scanner;

public class triangleclassification {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter three sides: ");
        int a = sc.nextInt();
        int b = sc.nextInt();
        int c = sc.nextInt();
        if (a + b <= c || a + c <= b || b + c <= a) {
            System.out.println("Invalid Triangle");
            return;
        }
        String type;
        if (a == b && b == c)
            type = "Equilateral";
        else if (a == b || b == c || a == c)
            type = "Isosceles";
        else
            type = "Scalene";
        System.out.println("Triangle Type: " + type);
        int max = Math.max(a, Math.max(b, c));
        int sumSq = a * a + b * b + c * c - max * max;
        if (max * max == sumSq)
            System.out.println("Right-Angled Triangle: Yes");
        else
            System.out.println("Right-Angled Triangle: No");
    }
}
