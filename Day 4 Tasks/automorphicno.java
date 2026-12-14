import java.util.Scanner;

public class automorphicno {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        if (n % 10 == (n * n) % 10)
            System.out.println("Automorphic");
        else
            System.out.println("Not Automorphic");
    }
}
