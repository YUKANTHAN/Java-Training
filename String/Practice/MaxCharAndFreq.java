<<<<<<< ours
import java.util.Scanner;

public class MaxCharAndFreq {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String str = sc.nextLine();
        int count = 0;
        int max = 0;
        char max_char = 'a';
        for (int i = 0; i < str.length(); i++) {
            count = 1;
            for (int j = i + 1; j < str.length(); j++) {
                if (str.charAt(i) == str.charAt(j))
                    count++;
                if (count > max) {
                    max = count;
                    max_char = str.charAt(i);
                }
            }
        }
        System.out.println(max_char + " " + max);
    }
}
=======
import java.util.Scanner;

public class MaxCharAndFreq {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String str = sc.nextLine();
        int count = 0;
        int max = 0;
        char max_char = 'a';
        for (int i = 0; i < str.length(); i++) {
            count = 1;
            for (int j = i + 1; j < str.length(); j++) {
                if (str.charAt(i) == str.charAt(j))
                    count++;
                if (count > max) {
                    max = count;
                    max_char = str.charAt(i);
                }
            }
        }
        System.out.println(max_char + " " + max);
    }
}
>>>>>>> theirs
