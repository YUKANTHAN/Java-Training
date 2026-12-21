import java.util.Scanner;

public class Factorial {
    int fact(int x){
        if(x == 0|| x==1)
            return 1;
        else
        return fact(x-1)*x;
    }
    public  static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        Factorial obj = new Factorial();
        int b= obj.fact(a);
        System.out.println(b);
    }
    
}   