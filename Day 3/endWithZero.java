import java.util.Scanner;

public class endWithZero {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter number:");
        int n= sc.nextInt();
        if (n%10==0){
            System.out.println(n+" Ending with zero");
        }
        else{
            System.out.println(n+" Not ending with zero");
        }
    }
}
