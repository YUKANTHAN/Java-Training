import java.util.Scanner;

public class search {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int arr[] = new int[n];
        int res = 0;
        for (int i = 0; i < n; i++)
            arr[i] = sc.nextInt();
        int k = sc.nextInt();
        for (int i = 0; i < n; i++) {
            if (arr[i] == k) {
                System.out.println("Element found at index " + (i + 1) + " ");
                res = 1;
            }
        }
        if (res == 0)
            System.out.println("Element not found");
    }
}
