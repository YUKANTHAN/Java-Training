import java.util.Scanner;

public class diamondo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= n - i; j++) {
                System.out.print(" ");
            }
            for (int j=1 ;j <= i  ; j++) {
                    System.out.print(j);
                   
                
            }
           for (int j = i - 1;j>0 ; j--) {
                    System.out.print(j);
                   
                
            }
            System.out.println();
        }

        for (int i = n-1; i >0; i--) {
            for (int j = 1; j <= n - i; j++) {
                System.out.print(" ");
            }
            for (int j=1 ;j <= i  ; j++) {
                    System.out.print(j);
                   
                
            }
           for (int j = i - 1;j>0 ; j--) {
                    System.out.print(j);
                   
                
            }
            System.out.println();
        }


        // for (int i = n - 1; i > 0; i--) {
        //     for (int j = 1; j <= n - i; j++) {
        //         System.out.print(" ");
        //     }
        //     for (int j = 1; j <= 2 * i - 1; j++)
        //         System.out.print("*");
        //     System.out.println();
        // }
        // for (int i = n -1; i >0; i--){
        // for(int j=1;j<=n-i;j++){
        // System.out.print(" ");
        // }
        // for(int j=1;j<=2*i-1;j++)
        // System.out.print("*");
        // System.out.println();
        // }

        // for (int i = 0 ; i <n; i++){
        // for(int k = 0;k<n;k++)
        // System.out.print(" ");
        // for(int j=0;j<n-i;j++){
        // System.out.print("* ");
        // }
        // for(int j=1;j<=2*i-1;j++)
        // System.out.print(" ");
        // System.out.println();
        // }

        // for(int i = 0 ; i<=n ; i++){
        // for (int j = 0 ;j<=n;j++){

        // if (j < i)
        // System.out.print(" ");
        // else
        // System.out.print("* ");
        // }
        // System.out.println();
        // }
    }
}
