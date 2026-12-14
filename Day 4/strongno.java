import java.util.Scanner;

public class strongno {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n =sc.nextInt();
        int og=n;
        int a = 0;
        int b=0;
        while(n!=0){
            int res =1 ;
            a =n%10;
            for(int i =1;i<=a;i++){
            res*=i;
            
        }
        n/=10;
        b+=res;
        

        }
        System.out.println(b);
        if(og ==b){
            System.out.print("It is a Strong Number");
        }
        else
            System.out.print("It is not a Strong Number");
    }
}
