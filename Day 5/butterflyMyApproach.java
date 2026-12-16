import java.util.Scanner;

public class butterflyMyApproach {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        for (int i = n-1 ; i >0; i--){
            for(int j=1;j<=n-i;j++){
                System.out.print("*");
            }
            for(int j=1;j<=2*i-1;j++)
                System.out.print(" ");
            for(int j=1;j<=n-i;j++){
                System.out.print("*");
            }
            System.out.println();
        }
        
        for(int i = 0 ; i<2*n-1;i++)
            System.out.print("*");
        System.out.println();
        
        for (int i = 1 ; i <n-1; i++){
            for(int j=1;j<=n-i;j++){
                System.out.print("*");
            }
            for(int j=1;j<=2*i-1;j++)
                System.out.print(" ");
            for(int j=1;j<=n-i;j++){
                System.out.print("*");
            }
            System.out.println();
        }
        for (int i =0 ; i<=2*n;i++)
            if(i==0 || i==2*n-2)
                System.out.print("*");
            else
                System.out.print(" ");
    }
}
