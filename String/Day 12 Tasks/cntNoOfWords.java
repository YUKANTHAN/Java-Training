<<<<<<< ours
import java.util.*;
public class cntNoOfWords{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        String str = sc.nextLine();
        Scanner words = new Scanner(str);
        int count = 0;
        while(words.hasNext()){
            count++;
            words.next();
        }
        System.out.println(count);
    }
=======
import java.util.*;
public class cntNoOfWords{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        String str = sc.nextLine();
        Scanner words = new Scanner(str);
        int count = 0;
        while(words.hasNext()){
            count++;
            words.next();
        }
        System.out.println(count);
    }
>>>>>>> theirs
}