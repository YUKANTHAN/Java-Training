import java.util.Scanner;

public class charReplacementMyApproach {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String str = sc.nextLine();
        StringBuilder res = new StringBuilder(str);
        String a = sc.nextLine();
        String b = sc.nextLine();
        for (int i=0;i<str.length();i++){
            if(str.charAt(i) ==a.charAt(0))
                res.replace(i,i+1,b);
        }
        
        System.out.println(res);
    }
}
