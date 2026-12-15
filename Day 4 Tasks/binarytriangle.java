import java.util.Scanner;

public class binarytriangle {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int a = 1;
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j < i; j++) {
                if((i+j)%2==0)
                    a=0;
                else
                    a=1;
                System.out.print(a + " ");
                // if (a == 1)
                //     a = 0;
                // else
                //     a = 1;
            }
            System.out.println();
        }
    }
}
