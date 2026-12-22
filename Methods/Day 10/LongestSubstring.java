import java.util.*;
public class longestSubstring{
    
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        String str = sc.nextLine();
        String current = "";
        int max = 0;
        int index =-1;
        for(int i=0;i<str.length();i++){
            char ch = str.charAt(i);
            index = current.indexOf(ch);
            if(index!=-1){
                current = current.substring(index+1);
            }
            current+=ch;
            max = Math.max(max , current.length());
        }
        System.out.println(max);


    }}




