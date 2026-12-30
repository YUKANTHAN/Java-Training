<<<<<<< ours
import java.util.Scanner;

public class minCharsForPalindrome {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String str = sc.nextLine();
        int start = 0;
        int end = str.length()-1;
        int count = 0;
        while(start<end){
            if(str.charAt(start) ==str.charAt(end)){
                start++;
                end--;
            }
            else{
                count++;
                end--;
            }
       

    }
    System.out.println(count);
}}
=======
import java.util.Scanner;

public class minCharsForPalindrome {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String str = sc.nextLine();
        int start = 0;
        int end = str.length()-1;
        int count = 0;
        while(start<end){
            if(str.charAt(start) ==str.charAt(end)){
                start++;
                end--;
            }
            else{
                count++;
                end--;
            }
       

    }
    System.out.println(count);
}}
>>>>>>> theirs
