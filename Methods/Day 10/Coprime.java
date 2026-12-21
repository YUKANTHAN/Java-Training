import java.util.Scanner;

public class Coprime {
    static boolean coprime(int a, int b){
        int arra[] = new int[a/2];
        int arrb[] = new int[b/2];
        int arra_index = 0;
        int arrb_index = 0;
        if(Math.abs(a-b) == 1)
            return true;
        
        

        for(int i=1;i<=a;i++){
            if(a%i==0){
                arra[arra_index++] = i;
            }
        }
        for(int i=1;i<=b;i++){
            if(b%i==0){
                arrb[arrb_index++]=i;
            }
        }
        for(int i=1;i<arra.length;i++){
            for(int j=1;j<arrb.length;j++){
                if(arra[i] == arrb[j]){
                    return false;
                }
            }
        }
        return true;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a =sc.nextInt();
        int b= sc.nextInt();
        // boolean res = coprime(a, b);
        if(coprime(a,b)){
            System.out.println("Coprime");
        }
        else
            System.out.println("Not Coprime");

    }
}
