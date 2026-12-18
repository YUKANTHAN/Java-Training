import java.util.Scanner;

public class firstNonRepeatingChar {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String str = sc.nextLine();
        char strarr[] = str.toCharArray();
        boolean visited[] = new boolean[strarr.length];
        char nonrpt[] = new char[strarr.length];
        int count = 0;
        for (int i = 0; i < strarr.length; i++) {
            if (visited[i] == true) {
                continue;
            }
            count = 1;
            for (int j = i + 1; j < strarr.length; j++) {
                if (strarr[i] == strarr[j]) {
                    count++;
                    visited[i] = true;
                    visited[j] = true;
                    break;
                }

            }
            visited[i] = true;
            if (count == 1) {
                nonrpt[0] = strarr[i];
                break;
            }
        }
        System.out.println(nonrpt[0]);
    }
}
