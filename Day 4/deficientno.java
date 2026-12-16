import java.util.Scanner;

public class deficientno {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int sum = 0;
        for (int i=1;i*i<=n;i++){
            if(n%i==0)
                if(n!=n/i){
                    sum+=i;
                    sum+=(n/i);
                }
        }
        System.out.println("Sum "+(sum+1));
        if(sum+1 < n)
            System.out.println("Deficient no");
        else
            System.out.println("Not Deficient no");
        
    }
}
