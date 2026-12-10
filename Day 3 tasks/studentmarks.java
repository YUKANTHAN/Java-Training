import java.util.Scanner;

public class studentmarks {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter three marks: ");
        int a = sc.nextInt();
        int b = sc.nextInt();
        int c = sc.nextInt();
        // abc
        if ((a > b && a > c) && b > c) {
            System.out.println("Ascending Order: " + c + " " + b + " " + a);
            System.out.println("Descending Order:" + a + " " + b + " " + c);
        }
        // acb
        if ((a > b && a > c) && c > b) {
            System.out.println("Ascending Order: " + b + " " + c + " " + a);
            System.out.println("Descending Order:" + a + " " + c + " " + b);
        }
        // bac
        if ((b > a && b > c) && a > c) {
            System.out.println("Ascending Order: " + c + " " + a + " " + b);
            System.out.println("Descending Order:" + b + " " + a + " " + c);
        }
        // bca
        if ((b > a && b > c) && c > a) {
            System.out.println("Ascending Order: " + a + " " + c + " " + b);
            System.out.println("Descending Order:" + b + " " + c + " " + a);
        }
        // cab
        if ((c > a && c > b) && a > b) {
            System.out.println("Ascending Order: " + b + " " + a + " " + c);
            System.out.println("Descending Order:" + c + " " + a + " " + b);
        }
        // cba
        if ((c > b && c > a) && b > a) {
            System.out.println("Ascending Order: " + a + " " + b + " " + c);
            System.out.println("Descending Order:" + c + " " + b + " " + a);
        }
    }
}
