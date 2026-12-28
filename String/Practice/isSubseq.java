import java.util.*;
public class isSubSeq{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        String str1= sc.nextLine();
        String str2 = sc.nextLine();
        int i=0;
        int j=0;
        
        boolean flag = false;
        while(i<str1.length() && j<str2.length()){
            if(str1.charAt(i) == str2.charAt(j)){
                i++;
            }
            j++;
        }
        if(i == str1.length())
            System.out.println("Subsequence");
        else
            System.out.println("Not Subsequence");
    }
}