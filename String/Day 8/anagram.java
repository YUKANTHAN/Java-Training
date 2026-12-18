import java.util.Scanner;

public class anagram {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String str = sc.nextLine();
        char[] strarr = str.toCharArray();
        String str2 = sc.nextLine();
        char[] str2arr = str2.toCharArray();
        boolean flag = false;
        for (int i = 0; i < str.length(); i++) {
            for (int j = 0; j < str2.length(); j++) {
                if (strarr[i] == str2arr[j])
                    flag = true;
            }
            break;
        }
        if (str.length() != str2.length())
            flag = false;
        if (flag == true)
            System.out.println("Anagram");
        else
            System.out.println("Not Anagrams");
    }
}
