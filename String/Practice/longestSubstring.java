<<<<<<< ours
import java.util.Scanner;

public class longestSubstring {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String str = sc.nextLine();
        String current = "";
        int index = -1;
        int max=0;
        for(int i=0;i<str.length();i++){
            index = current.indexOf(str.charAt(i));
            if(index != -1){
                current= current.substring(index+1);
            }
            
            current +=str.charAt(i);
            max = Math.max(max,current.length());
        }
        System.out.println(current +" "+max);
    }
}
=======
import java.util.Scanner;

public class longestSubstring {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String str = sc.nextLine();
        String current = "";
        int index = -1;
        int max=0;
        for(int i=0;i<str.length();i++){
            index = current.indexOf(str.charAt(i));
            if(index != -1){
                current= current.substring(index+1);
            }
            
            current +=str.charAt(i);
            max = Math.max(max,current.length());
        }
        System.out.println(current +" "+max);
    }
}
>>>>>>> theirs
