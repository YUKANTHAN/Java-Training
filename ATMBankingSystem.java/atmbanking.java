

import java.util.Scanner;

public class atmbanking {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        boolean flag = true;
        boolean pinstatus = false;
        int balance = 0;
        int trHistory[] = new int[1000];
        int trindex = 0;
        while (flag) {

            int pin = 1234;
            while (pinstatus == false) {
                for (int i = 2; i >= 0; i--) {
                    int checkpin = sc.nextInt();
                    if (i == 0) {
                        System.out.println("Your ATM account is temporarily locked.");
                        flag = false;
                        break;
                    }
                    if (checkpin != pin) {
                        System.out.println("Incorrect PIN!");
                        System.out.println("Attempts Remaining" + i);
                    }
                    if (checkpin == pin) {
                        System.out.println("Login Successful!\n" + "Welcome to ATM Banking System.");
                        pinstatus = true;
                        break;
                    }
                }

            }
            while (flag) {
                if (trindex == 10) {
                    System.out.println("Display transaction history full");
                    flag = false;
                    break;
                }
                System.out.println("=============== ATM MENU ===============\n" + //
                        "1. Check Balance\n" + //
                        "2. Deposit Money\n" + //
                        "3. Withdraw Money\n" + //
                        "4. Transaction History\n" + //
                        "5. Exit");
                System.out.print("Enter your choice: ");
                int menu = sc.nextInt();
                switch (menu) {
                    case 1:
                        System.out.println("Balance" + balance);
                        break;
                    case 2:

                        System.out.print("Enter deposit amount: ");
                        int depamt = sc.nextInt();
                        if (depamt <= 0) {
                            System.out.println("Invalid deposit amount");
                        } else {
                            System.out.println("Deposited Amount: " + depamt);
                            balance += depamt;
                            trHistory[trindex++] = depamt;
                            System.out.println("Updated Balance: " + balance);
                        }
                        break;
                    case 3:

                        System.out.print("Enter withdrawal amount: ");
                        int wdamt = sc.nextInt();
                        if (wdamt < 0) {
                            System.out.println("Invalid withdrawal amount");
                            break;
                        }
                        if (wdamt > balance - 500) {
                            if (wdamt < balance) {
                                System.out.println("You are advised to maintain a balance of ₹500");
                                break;
                            }
                            System.out.println("Insufficient Balance!");
                            System.out.println("Available Balance:" + balance);
                            break;
                        }
                        if (wdamt > 5000) {
                            System.out.println("Maximum Withdrawl limit should be within ₹ 5000");
                            break;
                        }
                        System.out.println("Withdrawal Successful!");
                        System.out.println("Withdrawn Amount: " + wdamt);
                        balance -= wdamt;
                        trHistory[trindex++] = -wdamt;
                        System.out.println("Remaining Balance:" + balance);
                        break;
                    case 4:
                        System.out.println("========== TRANSACTION HISTORY ==========");
                        for (int j : trHistory) {
                            if (j == 0) {
                                break;
                            }
                            if (j > 0) {
                                System.out.println("Deposit: " + j);
                            } else
                                System.out.println("Withdraw: " + (j * -1));
                        }
                        System.out.println("=========================================");
                        System.out.println("Current Balance: " + balance);
                        break;

                    case 5:
                        System.out.println("Thank you for using our ATM Banking System!\n" + //
                                "Have a nice day.");
                        flag = false;
                        break;
                    case 6:
                        System.out.println("Total Transactions: " + trindex);
                        int trmax = Integer.MAX_VALUE;
                        int ttldep = 0;
                        int ttlwd = 0;
                        for (int j : trHistory) {
                            if (j < 0)
                                ttlwd += j;
                            else
                                ttldep += j;
                            if (j < trmax) {
                                trmax = j;
                            }
                        }
                        System.out.println("Largest Withdrawl: " + (trmax * (-1)));
                        System.out.println("Total amount deposited: " + ttldep);
                        System.out.println("Total amount withdrawn: " + (ttlwd * (-1)));
                        System.out.println("Available transaction history capacity: " + (10 - trindex));
                    default:
                        System.out.println("Invalid Choice! Please select a valid option.");
                        break;
                }
            }

        }
    }
}


