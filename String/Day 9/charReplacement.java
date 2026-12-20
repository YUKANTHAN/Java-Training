import java.util.*;

public class charReplacement {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String str = sc.nextLine();
        StringBuilder res = new StringBuilder();
        char ch = sc.next().charAt(0);
        char chr = sc.next().charAt(0);
        for(int i=0;i<str.length();i++){
            if(str.charAt(i)== ch)
                res.append(chr);
            else
                res.append(str.charAt(i));
        }
        System.out.println(res);
    }
}
