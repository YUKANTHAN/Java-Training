import java.util.Scanner;

public class butterflyNumberPattern {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n= sc.nextInt();
        for (int i = 1;i<=n;i++){
            for(int j=1;j<=i;j++){
                System.out.print(j);
            }
            for(int j =1; j<=2*(n-i); j++){
                System.out.print(" ");
            }
            for(int j=1; j<=i; j++){
                System.out.print(i-j+1);
            }
            System.out.println();
        }

        for (int i = n-1;i>=1;i--){
            for(int j=1;j<=i;j++){
                System.out.print(j);
            }
            for(int j =1; j<=2*(n-i); j++){
                System.out.print(" ");
            }
            for(int j=1; j<=i; j++){
                System.out.print(i-j+1);
            }

            System.out.println();
        }
    }
}
