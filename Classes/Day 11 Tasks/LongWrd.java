<<<<<<< ours
import java.util.*;
public class LongWrd{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        String str  = sc.nextLine();
        Scanner words = new Scanner(str);
        String max = "";
        while(words.hasNext()){
            String word = words.next();
            
            if(word.length() > max.length()){
                max = word;
            }
        }
        System.out.println(max);
    }
=======
import java.util.*;
public class LongWrd{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        String str  = sc.nextLine();
        Scanner words = new Scanner(str);
        String max = "";
        while(words.hasNext()){
            String word = words.next();
            
            if(word.length() > max.length()){
                max = word;
            }
        }
        System.out.println(max);
    }
>>>>>>> theirs
}