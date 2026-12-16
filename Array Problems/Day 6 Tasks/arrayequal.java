import java.util.Scanner;

public class arrayequal {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int arr[] = new int[n];
        int arr2[] = new int[n];
        String res = "Arrays are Equal";
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        for (int i = 0; i < n; i++) {
            arr2[i] = sc.nextInt();
        }
        for (int i = 0; i < n; i++) {
            if (arr[i] == arr2[i]) {
                continue;
            } else {
                res = "Arrays are not equal";
                // System.out.println("Arrays are not equal");
                break;
            }

        }
        System.out.println(res);
    }
}
