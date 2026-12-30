<<<<<<< ours
import java.util.*;
public class charWithNxtAlpha{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        String str = sc.nextLine();
        StringBuilder res = new StringBuilder();
        for(int i=0;i<str.length();i++){
            if(str.charAt(i)=='z'){
                res.append('a');
                continue;
            }
            if(str.charAt(i)=='Z'){
                res.append('A');
                continue;
            }
            
            res.append((char)(str.charAt(i)+1));
        }
        System.out.println(res);
    }
=======
import java.util.*;
public class charWithNxtAlpha{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        String str = sc.nextLine();
        StringBuilder res = new StringBuilder();
        for(int i=0;i<str.length();i++){
            if(str.charAt(i)=='z'){
                res.append('a');
                continue;
            }
            if(str.charAt(i)=='Z'){
                res.append('A');
                continue;
            }
            
            res.append((char)(str.charAt(i)+1));
        }
        System.out.println(res);
    }
>>>>>>> theirs
}