<<<<<<< ours
import java.util.Scanner;

public class minCharsForPalindrome {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String str = sc.nextLine();
        StringBuilder palindrome = new StringBuilder();
        StringBuilder revpalindrome = new StringBuilder();
        for (int i = 0; i < str.length(); i++) {
            for (int j = str.length() - 1; j >= 0; j--) {
                if (str.charAt(i) == str.charAt(j)) {
                    if (str.indexOf(str.charAt(i)) != str.lastIndexOf(str.charAt(j))) {
                        palindrome.append(str.charAt(i));
                        revpalindrome.append(str.charAt(j));
                    } else
                        palindrome.append(str.charAt(i));
                }
            }
        }
        System.out.print(palindrome);
        for (int i = revpalindrome.length() - 1; i >= 0; i--) {
            System.out.print(revpalindrome.charAt(i));
        }
    }
}
=======
import java.util.Scanner;

public class minCharsForPalindrome {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String str = sc.nextLine();
        StringBuilder palindrome = new StringBuilder();
        StringBuilder revpalindrome = new StringBuilder();
        for (int i = 0; i < str.length(); i++) {
            for (int j = str.length() - 1; j >= 0; j--) {
                if (str.charAt(i) == str.charAt(j)) {
                    if (str.indexOf(str.charAt(i)) != str.lastIndexOf(str.charAt(j))) {
                        palindrome.append(str.charAt(i));
                        revpalindrome.append(str.charAt(j));
                    } else
                        palindrome.append(str.charAt(i));
                }
            }
        }
        System.out.print(palindrome);
        for (int i = revpalindrome.length() - 1; i >= 0; i--) {
            System.out.print(revpalindrome.charAt(i));
        }
    }
}
>>>>>>> theirs
