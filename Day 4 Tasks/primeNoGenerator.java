import java.util.Scanner;

public class primeNoGenerator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter N: ");
        int n = sc.nextInt();
        System.out.println("Prime Numbers:");
        for (int no = 2; no < n; no++) {
            int count = 0;
            for (int i = 2; i <= no; i++) {
                if (no % i == 0)
                    count++;
            }
            if (count == 1)
                System.out.print(no + " ");
        }
    }
}
