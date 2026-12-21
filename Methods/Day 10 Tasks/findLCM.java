import java.util.Scanner;

public class findLCM {
    static int gcd(int a, int b) {
        if (b == 0)
            return a;
        return gcd(b, a % b);
    }
    static int findLCM(int a, int b) {
        return (a / gcd(a, b)) * b;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        int lcm = arr[0];
        for (int i = 1; i < n; i++) {
            lcm = findLCM(lcm, arr[i]);
        }
        System.out.println(lcm);
    }
}
