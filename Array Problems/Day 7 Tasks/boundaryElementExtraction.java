import java.util.Scanner;

public class boundaryElementExtraction {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int arr[] = new int[n];
        int a = 2;
        if (n < 2)
            a = 1;
        int res[] = new int[a];
        for (int i = 0; i < n; i++)
            arr[i] = sc.nextInt();

        res[0] = arr[0];
        res[a - 1] = arr[n - 1];
        for (int i = 0; i < a; i++)
            System.out.print(res[i] + " ");
    }
}
