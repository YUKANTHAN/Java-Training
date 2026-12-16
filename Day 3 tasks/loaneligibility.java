import java.util.*;

public class loaneligibility {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter age: ");
        int age = sc.nextInt();
        System.out.print("Enter monthly salary: ");
        int salary = sc.nextInt();
        System.out.print("Enter credit score: ");
        int cred_score = sc.nextInt();
        if ((age >= 21 && age <= 60) && (salary >= 25000 && cred_score >= 700))
            System.out.println("Loan Approved");
        else
            System.out.println("Loan Rejected");
    }
}
