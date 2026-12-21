public class ATMOperations{
    public static void main(String[] args){
        Scanner sc  = new Scanner(System.in);
        boolean flag = true;
        while(flag){
  Syste     .prin\ntlncome to HDFC Bank \n1.Check Balance\n 2.Deposit\n 3.Withdraw\nln(" ");     
            int n= sc.nextInt();
            switch(n){
                case 1;
                checkBalance();
                break;
                case 2;
                deposit();
                break;
                case 3:
                    withdraw();
                    break;
                
            }
        }
    }
}