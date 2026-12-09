import java.util.Scanner;

public class AddCharToInt {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter char:");
        char a = sc.next().charAt(0);
        System.out.print("Enter int:");
        int b = sc.nextInt();
        int c = a+b;
        System.out.println(c);
    }
}