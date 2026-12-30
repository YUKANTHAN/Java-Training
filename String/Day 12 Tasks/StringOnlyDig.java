<<<<<<< ours
import java.util.*;
public class StringOnlyDig{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        String str = sc.nextLine();
        boolean flag = true;
        for(int i=0;i<str.length();i++){
            if(str.charAt(i)>='0' && str.charAt(i)<='9'){
                flag = true;
            }
            else{
                flag = false;
                break;
            }
        }
        if(flag == true)
            System.out.println("Only Digits");
        else
            System.out.println("Not Digits");
    }
=======
import java.util.*;
public class StringOnlyDig{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        String str = sc.nextLine();
        boolean flag = true;
        for(int i=0;i<str.length();i++){
            if(str.charAt(i)>='0' && str.charAt(i)<='9'){
                flag = true;
            }
            else{
                flag = false;
                break;
            }
        }
        if(flag == true)
            System.out.println("Only Digits");
        else
            System.out.println("Not Digits");
    }
>>>>>>> theirs
}