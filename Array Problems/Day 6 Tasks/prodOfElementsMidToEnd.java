import java.util.Scanner;

public class prodOfElementsMidToEnd {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int arr[] = new int[n];
        int prod = 1;
        for (int i = 0; i < n; i++)
            arr[i] = sc.nextInt();
        for (int i = (arr.length - 1) / 2; i < n; i++) {
            prod *= arr[i];
        }
        System.out.println(prod);
    }
}
