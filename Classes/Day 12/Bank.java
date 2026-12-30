<<<<<<< ours
public class BankDetails {
    int accid;
    int balance;
    BankDetails(int accid, int balance){
        this.accid = accid;
        this.balance = balance;
    }
    void deposit(int amt){
        balance+=amt;
    }
    void withdraw(int amt){
        if(amt < balance)
            balance-=amt;
    }
    void displayDetails(){
        System.out.println("Acc ID "+accid);
        System.out.println("Balance "+balance);
    }
    
}

public class Bank {
    public static void main(String[] args) {
        BankDetails bnk = new BankDetails(101, 200000);
        bnk.displayDetails();
        bnk.withdraw(200);
        bnk.displayDetails();
        bnk.deposit(600);
        bnk.displayDetails();
    }
}
=======
public class BankDetails {
    int accid;
    int balance;
    BankDetails(int accid, int balance){
        this.accid = accid;
        this.balance = balance;
    }
    void deposit(int amt){
        balance+=amt;
    }
    void withdraw(int amt){
        if(amt < balance)
            balance-=amt;
    }
    void displayDetails(){
        System.out.println("Acc ID "+accid);
        System.out.println("Balance "+balance);
    }
    
}

public class Bank {
    public static void main(String[] args) {
        BankDetails bnk = new BankDetails(101, 200000);
        bnk.displayDetails();
        bnk.withdraw(200);
        bnk.displayDetails();
        bnk.deposit(600);
        bnk.displayDetails();
    }
}
>>>>>>> theirs
