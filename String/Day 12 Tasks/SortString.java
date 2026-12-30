<<<<<<< ours
import java.util.*;
public class SortString{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        String str = sc.nextLine();
        char[] strArr = str.toCharArray();
        char temp = 'a';
        for(int k=0;k<str.length();k++){
        for(int i=0;i<str.length();i++){
            for(int j=i+1;j<str.length();j++){
                if(strArr[i] > strArr[j]){
                    temp = strArr[i];
                    strArr[i] = strArr[j];
                    strArr[j] = temp;
                }
            }
        }
        }
    System.out.println(strArr);
    }
=======
import java.util.*;
public class SortString{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        String str = sc.nextLine();
        char[] strArr = str.toCharArray();
        char temp = 'a';
        for(int k=0;k<str.length();k++){
        for(int i=0;i<str.length();i++){
            for(int j=i+1;j<str.length();j++){
                if(strArr[i] > strArr[j]){
                    temp = strArr[i];
                    strArr[i] = strArr[j];
                    strArr[j] = temp;
                }
            }
        }
        }
    System.out.println(strArr);
    }
>>>>>>> theirs
}