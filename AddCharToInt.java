import java.util.Scanner;

public class AddCharToInt {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        char a = sc.next().charAt(0);
        int b = sc.nextInt();
        int c = a;
        int d = b+c;
        System.out.println(d);
    }
}
