import java.util.Scanner;

public class armstrongno {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int og = n;
        int temp =n;
        int sum = 0;
        int count=0;
        int res = 0;
        while(temp!=0){
            temp=temp/10;
            count++;
        }
        int org= n;
        
        while(org>0){
            int d=org%10;
            int pow = 1;
            for (int i =1;i<=count;i++){

                pow*=d;
            }

            org/=10;
            res+=pow;
        }
        System.out.println(count);
        System.out.println(res);
        if (n==res)
            System.out.println("Armstrong No");
        else
            System.out.println("Not Armstrong No");
    }
}
