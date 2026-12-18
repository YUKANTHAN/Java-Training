import java.util.Scanner;

public class palindromeMyApproach {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String str = sc.nextLine();
        String strrev = "";
        char a[] = str.toCharArray();
        for(int i =a.length-1;i>=0;i--){
            char ch = str.charAt(i);
            strrev+=ch;
        }
        // System.out.println(strrev);
        if (str.equals(strrev))
            System.out.println("Palindome");
        else
            System.out.println("Not Palindrome");
        
    }
}
