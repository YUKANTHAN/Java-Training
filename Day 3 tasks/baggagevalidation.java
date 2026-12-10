import java.util.Scanner;

public class baggagevalidation {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter ticket category: ");
        String category = sc.next();
        System.out.print("Enter baggage weight: ");
        int weight = sc.nextInt();
        int allowance = 0;
        if (category.equalsIgnoreCase("Economy"))
            allowance = 15;
        else if (category.equalsIgnoreCase("Business"))
            allowance = 25;
        else if (category.equalsIgnoreCase("First Class") || category.equalsIgnoreCase("FirstClass"))
            allowance = 35;
        int extra = weight - allowance;
        if (extra <= 0) {
            System.out.println("Baggage Status: Accepted");
        } else if (extra > 10) {
            System.out.println("Baggage Status: Rejected");
            System.out.println("Reason: Baggage exceeds the permitted limit");
        } else {
            System.out.println("Baggage Status: Accepted");
            System.out.println("Extra Weight: " + extra + " kg");
            System.out.println("Additional Charge: Rs." + (extra * 500));
        }
    }
}
