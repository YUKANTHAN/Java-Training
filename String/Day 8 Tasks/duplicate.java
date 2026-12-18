import java.util.Scanner;

public class duplicate {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String str = sc.nextLine();
        char a[] = str.toCharArray();
        boolean visited[] = new boolean[a.length];
        for (int i = 0; i < a.length; i++) {
            if (visited[i] == true)
                continue;
            for (int j = i + 1; j < a.length - 1; j++) {

                if (a[i] == a[j]) {
                    visited[j] = true;
                }
            }

        }
        for (int i = 0; i < a.length; i++) {
            if (visited[i] == false)
                System.out.print(a[i]);
        }
    }
}