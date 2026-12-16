import java.util.Scanner;
public class endWithSeven {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number:");
        int n= sc.nextInt();
        if (n%10==7){
            System.out.println(n+" Ending with seven");
        }
        else{
            System.out.println(n+" Not ending with seven");
        }
    }
}


