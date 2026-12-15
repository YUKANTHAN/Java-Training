import java.util.Scanner;

public class primefactor {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int og =n;
        int i =2;
        int a=0;
        boolean res = true;
        while(n!=1){

            if(n%i==0){
                n/=i;
                if(i==a){
                    continue;
                }
                System.out.print(i+" ");
                a = i;
            }
            else 
                i++;
        }
    }
}
