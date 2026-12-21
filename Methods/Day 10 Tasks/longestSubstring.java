import java.util.Scanner;

public class longestSubstring {
    static int lengthOfLongestSubstring(String s) {
        int maxLen = 0;
        for (int i = 0; i < s.length(); i++) {
            boolean[] seen = new boolean[256];
            int len = 0;
            for (int j = i; j < s.length(); j++) {
                if (seen[s.charAt(j)]) {
                    break;
                }
                seen[s.charAt(j)] = true;
                len++;
            }
            if (len > maxLen) {
                maxLen = len;
            }
        }
        return maxLen;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();
        System.out.println(lengthOfLongestSubstring(s));
    }
}
