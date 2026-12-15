import java.util.Scanner;

public class factsumtriangle {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int fact = 1;
        for (int i = 1; i <= n + 1; i++) {
            fact = 1;
            for (int j = 1; j < i; j++) {

                fact *= j;
                System.out.print(fact + " ");
            }
            System.out.println();
        }
    }
}
