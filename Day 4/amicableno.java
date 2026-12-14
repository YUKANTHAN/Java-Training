import java.util.Scanner;

public class amicableno {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n1 = sc.nextInt();
        int n2 = sc.nextInt();
        int sum1 = 0;
        int sum2 = 0;

        for (int i = 1; i * i <= n1; i++) {
            if(n1%i==0)
                if(n1!=n1/i){
                    sum1+=i;
                    sum1+=(n1/i);
                }
        }
        sum1++;
        System.out.println("Sum 1: "+(sum1));


        for (int i=1;i*i<=n2;i++){
            if(n2%i==0)
                if(n2!=n2/i){
                    sum2+=i;
                    sum2+=(n2/i);
                }
        }
        sum2++;
        System.out.println("Sum 2: "+(sum2));


        if(n1==sum2 && n2==sum1)
            System.out.println("Amicable no");
        else
            System.out.println("Not Amicable no");
        
    }
}
