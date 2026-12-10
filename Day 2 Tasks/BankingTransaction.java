import java.util.Scanner;

public class BankingTransaction {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int amount = sc.nextInt();
        int remaining = amount % 500;
        System.out.println(remaining);
    }
}
