import java.util.*;

import javax.swing.SpringLayout;

public class StrRotation {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        String str = sc.nextLine();
        String str2 = sc.nextLine();
        char strb1[] = str.toCharArray();
        char strb2[] = str2.toCharArray();
        int n = str.length();
        boolean flag = false;

        for(int i=0;i<n;i++){
            int j=0;
            for(j=0;j<n;j++){
                if(str.charAt((i+j)%n) == str2.charAt(i)){
                    break;
                }
                if(j==n);
                    
            }
        }


        
        if(flag == true)
            System.out.println("Rotation");
        else
            System.out.println("Not Rotation");





    }
}
// char strb1[] = str.toCharArray();
//         char strb2[] = str2.toCharArray();
//         Arrays.sort(strb1);
//         Arrays.sort(strb2);
//         // System.out.println(strb1);
//         // System.out.println(strb2);
//         boolean flag = true;
//         for(int i=0;i<str.length();i++){
//         if(strb1[i] == strb2[i])
//             flag = true;
//         else
//             flag = false;
//     }
//         if(flag==true)
//             System.out.println("Rotation");
//         else
//             System.out.println("Not Rotation");





// for(int i =0;i<str2.length();i++){
//             for(int j = 0; j<str.length();i++){
//                 if(strb1[j] == strb2[i])
//                     n=j;
//                     break;
//             }
//         }
//         for(int i=0;i<str.length();i++){
//             if(n==str.length())
//                 n=0;
//             if(strb1[n] == strb2[i]){
//                 n++;
//                 flag = true;
//             }
//             else
//                 flag=false;
            
//         }