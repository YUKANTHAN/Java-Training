<<<<<<< ours
import java.util.Scanner;
abstract class BankAccount{
     String BankUser;
     int pin;
    int balance;
    abstract void pay();
}
public class BankClass extends BankAccount{
    protected String BankUser;
    protected  int pin;
    protected int balance;
    @Override 
    void pay(){
         System.out.println("Payment Completed");
    }
} 

public class Bank {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        BankClass user1 = new BankClass() ;
        user1.BankUser = sc.nextLine();
        user1.pin = sc.nextInt();
        user1.balance = sc.nextInt();
        user1.pay();

        BankClass user2 = new BankClass();
        user2.BankUser = sc.nextLine();
        user2.pin = sc.nextInt();
        user2.balance = sc.nextInt();
        user2.pay();
    }
}
=======
import java.util.Scanner;
abstract class BankAccount{
     String BankUser;
     int pin;
    int balance;
    abstract void pay();
}
public class BankClass extends BankAccount{
    protected String BankUser;
    protected  int pin;
    protected int balance;
    @Override 
    void pay(){
         System.out.println("Payment Completed");
    }
} 

public class Bank {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        BankClass user1 = new BankClass() ;
        user1.BankUser = sc.nextLine();
        user1.pin = sc.nextInt();
        user1.balance = sc.nextInt();
        user1.pay();

        BankClass user2 = new BankClass();
        user2.BankUser = sc.nextLine();
        user2.pin = sc.nextInt();
        user2.balance = sc.nextInt();
        user2.pay();
    }
}
>>>>>>> theirs
