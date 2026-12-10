import java.util.Scanner;

public class noOfDigits {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter no: ");
        int n = sc.nextInt();
        int i=0;
        while(n!=0){
            n=n/10;
            i++;
        }
        System.out.println("No of digits: "+i);
    }
}