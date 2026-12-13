import java.util.Scanner;

public class unicodeUppercase {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int n = sc.nextInt();
        if (n >= 65 && n <= 90)
            System.out.println("Uppercase Character (" + (char) n + ")");
        else
            System.out.println("Not an Uppercase Character");
    }
}
