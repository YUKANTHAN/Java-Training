import java.util.Scanner;

public class findMostFrequentCharacter {
    static void findMostFrequentCharacter(String s) {
        int[] freq = new int[256];
        for (int i = 0; i < s.length(); i++) {
            freq[s.charAt(i)]++;
        }
        int maxFreq = 0;
        char result = 0;
        for (int i = 0; i < s.length(); i++) {
            if (freq[s.charAt(i)] > maxFreq) {
                maxFreq = freq[s.charAt(i)];
                result = s.charAt(i);
            }
        }
        System.out.println(result + " " + maxFreq);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();
        findMostFrequentCharacter(s);
    }
}
