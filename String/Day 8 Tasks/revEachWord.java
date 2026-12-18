import java.util.Scanner;

public class revEachWord {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String str = sc.nextLine();
        Scanner words = new Scanner(str);

        while (words.hasNext()) {
            String word = words.next();
            char[] strarr = word.toCharArray();
            for (int i = strarr.length - 1; i >= 0; i--) {
                System.out.print(strarr[i]);
            }
            if (words.hasNext())
                System.out.print(" ");
        }

    }
}
