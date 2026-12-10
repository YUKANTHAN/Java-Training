import java.util.Scanner;

public class elLast2digits {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n= sc.nextInt();
        n/=100;
        System.out.println(n);
    }
}
