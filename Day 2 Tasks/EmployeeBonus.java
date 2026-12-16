import java.util.Scanner;

public class EmployeeBonus {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int score = sc.nextInt();
        int exp = sc.nextInt();
        int bonus = (exp < 1) ? 0 : (score > 90 ? 10000 : 5000);
        System.out.println(bonus);
    }
}
