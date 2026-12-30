<<<<<<< ours
import java.util.Scanner;

public class ArithmeticExpection {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        float a = sc.nextInt();
        float b = sc.nextInt();
        try{
            if(b==0){
                throw new ArithmeticException("Div by 0 not possible");
            }
            float c = a/b;
            System.out.println(c);
        }
        catch(ArithmeticException e){
            System.out.println("Arithmetic Exception "+e.getMessage());
        }
    }
}
=======
import java.util.Scanner;

public class ArithmeticExpection {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        float a = sc.nextInt();
        float b = sc.nextInt();
        try{
            if(b==0){
                throw new ArithmeticException("Div by 0 not possible");
            }
            float c = a/b;
            System.out.println(c);
        }
        catch(ArithmeticException e){
            System.out.println("Arithmetic Exception "+e.getMessage());
        }
    }
}
>>>>>>> theirs
