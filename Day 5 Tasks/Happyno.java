import java.util.Scanner;

public class Happyno {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int og = n;
        int hap = 1;
        for (int i = 0; i < 1000; i++) {
            hap = 0;
            while (og != 0) {
                hap = hap + ((og % 10) * (og % 10));
                og /= 10;

            }
            System.out.println(hap);
            og = hap;
            if (hap == 1) {

                break;

            }

        }
        if (hap == 1) {
            System.out.println("Happy Number");

        } else
            System.out.println("Not Happy Number");

    }
}