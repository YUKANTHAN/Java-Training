import java.util.Scanner;

public class primeNoGenerator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int count = 0;
        for (int z = 1; z <= n; z++) {
            for (int i = 2; i * i <= n; i++) {
                if (z % i == 0)
                    count++;
            }
        }
        if (count == 1)
            System.out.println("Prime");
        else
            System.out.println("Not Prime");
    }
}
