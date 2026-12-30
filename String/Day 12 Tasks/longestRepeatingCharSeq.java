<<<<<<< ours
import java.util.*;
public class longestRepeatingCharSeq{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        String str = sc.nextLine();
        int i=0;
        int j=1;
        int count =1;
        int max = 0;
        while(i!=str.length() && j!= str.length()){
            
            if(str.charAt(i) == str.charAt(j)){
                count++;
                j++;
            }
            else{
                i=j;
                j=i+1;
                // max = Math.max(count,max);
                count = 1;
            }
            max = Math.max(count,max);
            
        }
        System.out.println(max);
    }
=======
import java.util.*;
public class longestRepeatingCharSeq{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        String str = sc.nextLine();
        int i=0;
        int j=1;
        int count =1;
        int max = 0;
        while(i!=str.length() && j!= str.length()){
            
            if(str.charAt(i) == str.charAt(j)){
                count++;
                j++;
            }
            else{
                i=j;
                j=i+1;
                // max = Math.max(count,max);
                count = 1;
            }
            max = Math.max(count,max);
            
        }
        System.out.println(max);
    }
>>>>>>> theirs
}