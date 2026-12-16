import java.util.Scanner;

public class duplicateElement {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int arr[] = new int[n];
        for (int i = 0; i < n; i++)
            arr[i] = sc.nextInt();
        boolean visited[] = new boolean[n];
        for (int i = 0; i < n; i++) {

            for (int j = i + 1; j < n - 1; j++) {
                if (visited[i] == true)
                    continue;

                else if (arr[i] == arr[j]) {
                    System.out.print(arr[i] + " ");
                    visited[j] = true;
                }

            }
            visited[i] = true;
        }
    }
}
