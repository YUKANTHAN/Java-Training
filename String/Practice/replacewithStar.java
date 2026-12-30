<<<<<<< ours
import java.util.*;

public class replacewithStar {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String str = sc.nextLine();
        String res = "";
        for (int i = 0; i < str.length(); i++) {
            if (str.charAt(i) == 'a' || str.charAt(i) == 'e' || str.charAt(i) == 'i' || str.charAt(i) == 'o'
                    || str.charAt(i) == 'u') {
                res += "*";
            } else
                res += str.charAt(i);
        }
        System.out.println(res);
    }
}
=======
import java.util.*;

public class replacewithStar {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String str = sc.nextLine();
        String res = "";
        for (int i = 0; i < str.length(); i++) {
            if (str.charAt(i) == 'a' || str.charAt(i) == 'e' || str.charAt(i) == 'i' || str.charAt(i) == 'o'
                    || str.charAt(i) == 'u') {
                res += "*";
            } else
                res += str.charAt(i);
        }
        System.out.println(res);
    }
}
>>>>>>> theirs
