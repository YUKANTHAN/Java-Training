import java.util.*;

public class longCommonPrefix {
    public static void main(String[] args){
    Scanner sc = new Scanner(System.in);
    int n = sc.nextInt();
    n+=1;
    StringBuilder res =new StringBuilder();
    String[] StrArr = new String[n];
    for(int i=0;i<n;i++){
        StrArr[i] = sc.nextLine();
    }
    for(int i=0;i<StrArr.length;i++){
    for(int j=0;j<StrArr[i].length();j++){
            for(int k=0;k<StrArr[i+1].length();k++){
                if(StrArr[i].charAt(j)== StrArr[i+1].charAt(k)){

                    res.append(StrArr[0].charAt(j));

                }
            }
        }
    }

    for(int i =0;i<StrArr.length;i++)
        System.out.println(StrArr[i]+" ");
    System.out.println(res);
    

}
}
// import java.util.Scanner;

// public class longCommonPrefix {
//     static String commonPrefix(String[] arr, int n) {
//         String prefix = arr[0];
//         for (int i = 1; i < n; i++) {
//             while (arr[i].indexOf(prefix) != 0) {
//                 prefix = prefix.substring(0, prefix.length() - 1);
//                 if (prefix.isEmpty()) {
//                     return "-1";
//                 }
//             }
//         }
//         return prefix;
//     }
//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);
//         int n = sc.nextInt();
//         sc.nextLine();
//         String[] arr = new String[n];
//         for (int i = 0; i < n; i++) {
//             arr[i] = sc.nextLine();
//         }
//         System.out.println(commonPrefix(arr, n));
//     }
// }
