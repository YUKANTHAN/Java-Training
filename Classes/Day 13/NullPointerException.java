<<<<<<< ours
import java.util.Scanner;

public class NullPointerException {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String str = sc.nextLine();
        String st;
        try{
            System.out.println(str);
        }
        catch(Exception e){
            System.out.println("Null Pointer Exception ");
        }
    }
}
=======
import java.util.Scanner;

public class NullPointerException {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String str = sc.nextLine();
        String st;
        try{
            System.out.println(str);
        }
        catch(Exception e){
            System.out.println("Null Pointer Exception ");
        }
    }
}
>>>>>>> theirs
