import java.util.Scanner;

public class check2ndDigit7 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n= sc.nextInt();
        
        System.out.println(((n/=100)%10==7)?"Yes":"No");
    }
}
