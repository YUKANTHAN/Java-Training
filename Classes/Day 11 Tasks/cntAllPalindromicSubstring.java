<<<<<<< ours
import java.util.*;
public class cntAllPalindromicSubstring{
    boolean isPalindrome(String str){
        int st =0;
        int
    }
    public static void main(String[] args){
        String str = sc.nextLine();
        int count = 0;
        for(int i=0;i<str.length()-1;i++){
            for(int j=i;j<str.length();j++){
                if(isPalindrome(str.substring(i,j+1)))
                    count++;

            }
        }
        System.out.println(count);
    }
}

// Scanner sc = new Scanner(System.in);
//         String st = sc.nextLine();
//         StringBuilder str = new StringBuilder(st);
//         String word ="";
//         int index = 0;
//         int count=0;
//         boolean flag = true;
//         for(int i=0;i<str.length();i++){
//             for(int j=i;j<str.length();j++){
//                 for(int k=i;k <= j;k++){
//                     System.out.print(str.charAt(k));
//                     word+=str.charAt(k);
//                     flag = true;
//                     index = word.length()-1;
//                     for(int y=0;y<word.length();y++){
//                         if(word.charAt(y) != word.charAt(index)){
//                             flag = false;
//                             break;
//                         }
//                         index--;
//                     }
                    
//                 }
//             System.out.println();
//             if(flag == true)
//                         count++;
//             }
            
//         }
=======
import java.util.*;
public class cntAllPalindromicSubstring{
    boolean isPalindrome(String str){
        int st =0;
        int
    }
    public static void main(String[] args){
        String str = sc.nextLine();
        int count = 0;
        for(int i=0;i<str.length()-1;i++){
            for(int j=i;j<str.length();j++){
                if(isPalindrome(str.substring(i,j+1)))
                    count++;

            }
        }
        System.out.println(count);
    }
}

// Scanner sc = new Scanner(System.in);
//         String st = sc.nextLine();
//         StringBuilder str = new StringBuilder(st);
//         String word ="";
//         int index = 0;
//         int count=0;
//         boolean flag = true;
//         for(int i=0;i<str.length();i++){
//             for(int j=i;j<str.length();j++){
//                 for(int k=i;k <= j;k++){
//                     System.out.print(str.charAt(k));
//                     word+=str.charAt(k);
//                     flag = true;
//                     index = word.length()-1;
//                     for(int y=0;y<word.length();y++){
//                         if(word.charAt(y) != word.charAt(index)){
//                             flag = false;
//                             break;
//                         }
//                         index--;
//                     }
                    
//                 }
//             System.out.println();
//             if(flag == true)
//                         count++;
//             }
            
//         }
>>>>>>> theirs
//         System.out.println(count);