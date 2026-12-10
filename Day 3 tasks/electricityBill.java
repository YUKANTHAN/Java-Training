import java.util.*;

public class electricityBill {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int b = sc.nextInt();
        int c;
        if (a % 2 == 0 && b % 2 == 0)
            c = a * b;
        else
            c = a + b;
        System.out.println(c);
    }
}