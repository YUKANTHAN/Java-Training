import java.util.*;

public class LongestPalindromicSubs {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String str = sc.nextLine();

        String[] substr = new String[100];
        String curr = "";
        String max_String = "";
        int index = 0;
        int max = 0;

        for (int i = 0; i < str.length(); i++) {
            for (int j = i; j < str.length(); j++) {
                for (int k = i; k < j + 1; k++) {
                    curr += str.charAt(k);
                }
                substr[index++] = curr;
                curr = "";
            }
        }

        for (int i = 0; i < index; i++) {
            int st = 0;
            int end = substr[i].length() - 1;
            boolean flag = true;

            while (st < end) {
                if (substr[i].charAt(st) != substr[i].charAt(end)) {
                    flag = false;
                    break;
                }
                st++;
                end--;
            }

            if (flag == true) {
                if (substr[i].length() > max) {
                    max = substr[i].length();
                    max_String = substr[i];
                }
            }
        }

        System.out.println(max_String);
    }
}