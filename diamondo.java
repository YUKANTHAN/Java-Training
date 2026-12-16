import java.util.Scanner;

public class diamondo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int og =n;
        int a = 1;
        for (int i = 1 ; i <=n; i++){
            for(int j=1;j<=n-i;j++){
                System.out.print(" ");
            }
            a=1;
            for(int j=1;j<=2*i-1;j++){
                System.out.print(a);

            if(a<og){
                a++;
            }
            else{
                a--;
                og--;
            }
        }


            System.out.println();
        }
        for (int i = n-1 ; i >0; i--){
            for(int j=1;j<=n-i;j++){
                System.out.print(" ");
            }
            for(int j=1;j<=2*i-1;j++){
                System.out.print(a);
            if(a<og){
                a++;
            }
            else{
                a--;
                og--;
            }
            System.out.println();
        }
        
    }
}
}
