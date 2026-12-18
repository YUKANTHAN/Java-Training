import java.util.Scanner;

public class charfreq {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String str = sc.nextLine();
        char strarr[] = str.toCharArray();
        boolean visited[] = new boolean[strarr.length];
        int count = 0;
        for (int i = 0; i < strarr.length; i++) {
            if (visited[i] == true)
                continue;
            count = 1;
            for (int j = i + 1; j < strarr.length; j++) {
                if (strarr[i] == strarr[j]) {
                    count++;
                    visited[j] = true;
                }
            }
            visited[i] = true;
            System.out.println(strarr[i] + " - " + count);
        }
    }
}
