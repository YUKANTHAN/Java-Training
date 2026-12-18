import java.util.Scanner;
public class alternatesign {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int arr[] = new int[n];
        int neg[] = new int[n];
        int pos[] = new pos[n];
        int pos=0;
        int neg=0;
        for (int i = 0; i < n; i++)
            arr[i] = sc.nextInt();
        for(int i=0;i<n;i++){
            if( arr[i]>0){
            
                pos[pos++]=arr[i];
                
            
            }
            else {
                neg[neg++]= arr[i];
                
            }
            int k=0
            while(pos<n && neg <n && k<n){
                arr[k]= arr[pos++];
                arr[k] = arr[neg++];
            }
            
        }
    }}



































// public class alternatesign {
//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);
//         int n = sc.nextInt();
//         int arr[] = new int[n];
//         for (int i = 0; i < n; i++)
//             arr[i] = sc.nextInt();
//         for (int i = 0; i < n; i++) {
//             if (i % 2 == 0)
//                 for(int j=0;j<n;j++){
//                     if(arr[j]>0){
//                     System.out.print(arr[j]+" ");
//                     break;
//                     }
            
//                 }
//             else
//                 for(int j=0;j<n;j++){
//                     if(arr[j]<0){
//                         System.out.print(arr[j]+" ");
//                         break;
//                     }
//                 }
//             }
//         }
//     }

