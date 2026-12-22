import java.util.*;
public class longestSubstring{
    static  void Longsub(StringBuilder str){
        StringBuilder str2 = new StringBuilder();
        int i=0;
        int j=0;
        while(i!=str.length()){
        boolean flag = true;
        while(flag == true){
            if(i==str.length()-1){
            flag = false;
            }
            str2.append(str.charAt(i++));
        }
        for (int z=0;z<100;z++){
        for(int k=0;k<str2.length();k++){
            for(int l=k+1;l<str2.length();l++){
                if(str2.charAt(k)==str2.charAt(l)){
                    str2.deleteCharAt(k);
                }
            }
        }
        }
        System.out.println(str2);
        System.out.println(str2.length());
    }
    // public static void main(String[] args){
    //     Scanner sc = new Scanner(System.in);
    //     String st = sc.nextLine();
    //     StringBuilder str = new StringBuilder(st);
    //     Longsub(str);
    // }
}
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        String st = sc.nextLine();
        StringBuilder str = new StringBuilder(st);
        Longsub(str);
    }}
// import java.util.Scanner;

// public class longestSubstring {
//     static int lengthOfLongestSubstring(String s) {
//         int maxLen = 0;
//         for (int i = 0; i < s.length(); i++) {
//             boolean[] seen = new boolean[256];
//             int len = 0;
//             for (int j = i; j < s.length(); j++) {
//                 if (seen[s.charAt(j)]) {
//                     break;
//                 }
//                 seen[s.charAt(j)] = true;
//                 len++;
//             }
//             if (len > maxLen) {
//                 maxLen = len;
//             }
//         }
//         return maxLen;
//     }
//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);
//         String s = sc.nextLine();
//         System.out.println(lengthOfLongestSubstring(s));
//     }
// }
