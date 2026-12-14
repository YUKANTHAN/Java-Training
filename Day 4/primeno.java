import java.util.Scanner;

public class primeno {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        boolean res = true;
        if (n<0)
            System.out.println("Invalid no");
        else{
        for (int i = 2;i*i<=n;i++){
            
                if (n%i==0){
                    res = false;
                    break;
                }
        } 
        if (res == true)
            System.out.print("Prime No");   
        else{
                System.out.println("Not Prime no");
                  
            }
        }
    }
}
