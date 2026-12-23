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


// String res = "";
//         int count = res.length();
//         {
//             for (int i = 0; i < str.length(); i++) {
//                 for (int j = i + 1; j < str.length(); j++) {
//                     if (str.charAt(i) != str.charAt(j)) {
//                         for (int z = 0; z < str.substring(i, j + 1).length(); z++) {
//                             for (int y = z + 1; z < str.substring(i, j + 1).length(); y++) {
//                                 if (str.charAt(z) == str.charAt(y)) {
//                                     break;
//                                 }
//                                 if (str.substring(i, j + 1).length() > count) {
//                                     res = str.substring(i, j + 1);
//                                     count = res.length();
//                                 } else
//                                     break;
//                             }
//                         }
//                     }
//                 }
//             }

//             System.out.println(res + " " + count);
//         }