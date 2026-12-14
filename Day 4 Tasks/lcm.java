import java.util.Scanner;

public class lcm {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n1 = sc.nextInt();
        int n2 = sc.nextInt();
        for (int i = 1; i < n1 + n1; i++) {
            for (int j = 1; j < n2 + n2; j++) {
                if (i * n1 == j * n2) {
                    System.out.println(i * n1 + " " + j * n2);
                    break;
                }
            }
        }
    }
}
