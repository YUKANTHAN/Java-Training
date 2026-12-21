import java.util.*;

public class longestSubstring {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String st = sc.nextLine();
        StringBuilder str = new StringBuilder(st);
        StringBuilder str2 = new StringBuilder();
        int i = 0;
        int j = 0;
        while(i!=str.length){
            str2.append(str.charAt(i++));
        }
        for(int k=0;k<str2.length();k++){
            for(int l=k;k<str2.length();l++){
                if(str2.charAt(k) == str2.charAt(l)){
                    str2.
                }
            }
        }
    
        System.out.println(str);
        System.out.println(str2);
        }
}}