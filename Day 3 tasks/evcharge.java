import java.util.*;

public class evcharge {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter battery percentage: ");
        int n = sc.nextInt();
        if (n > 80 && n <= 100)
            System.out.println("Charging Not Recommended");

        if (n > 50 && n <= 80)
            System.out.println("Slow Charging");

        if (n > 20 && n <= 50)
            System.out.println("Normal Charging");

        if (n < 20 && n > 0)
            System.out.println("Emergency Charging");

        if (n < 0 || n > 100)
            System.out.println("Invalid");
    }
}
