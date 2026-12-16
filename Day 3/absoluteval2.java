import java.util.Scanner;
import java.util.*;
public class absoluteval2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int b=sc.nextInt();
        int c= a-b;
        if (c<0){
            c*=(-1);
        }
        System.out.println(c);
    }
}
