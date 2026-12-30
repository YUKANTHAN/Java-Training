<<<<<<< ours
import java.util.*;
public class toggleCase{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        String st = sc.nextLine();
        StringBuilder str = new StringBuilder(st);
        for(int i=0;i< str.length();i++){
            if(Character.isUpperCase(st.charAt(i)))
                str.setCharAt(i,Character.toLowerCase(str.charAt(i)));
            else
                str.setCharAt(i,Character.toUpperCase(str.charAt(i)));
        }
        System.out.println(str);
    }
=======
import java.util.*;
public class toggleCase{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        String st = sc.nextLine();
        StringBuilder str = new StringBuilder(st);
        for(int i=0;i< str.length();i++){
            if(Character.isUpperCase(st.charAt(i)))
                str.setCharAt(i,Character.toLowerCase(str.charAt(i)));
            else
                str.setCharAt(i,Character.toUpperCase(str.charAt(i)));
        }
        System.out.println(str);
    }
>>>>>>> theirs
}