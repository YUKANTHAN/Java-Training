import java.util.Scanner;

public class printPrimes {
    static boolean isPrime(int n) {
        if (n < 2)
            return false;
        for (int i = 2; i * i <= n; i++) {
            if (n % i == 0)
                return false;
        }
        return true;
    }
    static void printPrimes(int[] arr) {
        boolean found = false;
        for (int i = 0; i < arr.length; i++) {
            if (isPrime(arr[i])) {
                if (found)
                    System.out.print(" ");
                System.out.print(arr[i]);
                found = true;
            }
        }
        if (!found)
            System.out.print(-1);
        System.out.println();
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        printPrimes(arr);
    }
}
