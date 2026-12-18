import java.util.Scanner;

public class srtingrev {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String str = sc.nextLine();
        char str1[] = str.toCharArray();
        String  strrev = "";
        for(int i=str1.length-1;i>=0;i--){
            char ch = str.charAt(i);
            strrev = strrev + ch;
        }
        System.out.println(strrev);
            
    }
}
