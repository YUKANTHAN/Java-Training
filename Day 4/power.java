import java.util.Scanner;

public class power {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter base: ");
        int base = sc.nextInt();
        System.out.print("Enter power: ");
        int power = sc.nextInt();
        int res = 1;
        for (int i=0;i<power;i++){
            res*=base;
        }
        System.out.println(res);
    }
}
