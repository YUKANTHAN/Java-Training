import java.util.Scanner;

public class rotateninetydegree {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int m= sc.nextInt();
        int arr[][] = new int[n][m];
        for (int i=0;i<n;i++)
            for(int j=0 ; j<m;j++)
                arr[i][j] = sc.nextInt();
        for (int i=0;i<n;i++){
            for(int j=0 ; j<n;j++)
                System.out.print(arr[i][j]);
            System.out.println();
        }
        int transpose[][] = new int[m][n];
        for(int j = 0;j<n;j++){
             for(int i=0;i<n;i++){
                transpose[j][i] = arr[i][j];
                //System.out.print(arr[i][j]);
             }
            //System.out.println();
        }
        // for(int i=0;i<n;i++){
        //     for(int j=0;j<m;j++){
        //         System.out.print(transpose[i][j]+" ");
        //     }
        //     System.out.println();
        // }
        int row=0;
        int temp=0;
        for(int j=0;j<m;j++){
            temp=transpose[j][row];
            transpose[j][row]= transpose[j][n-1];
            transpose[j][n-1]= temp;
        }
        
        
        
        for(int j=0;j<m;j++){
            temp=transpose[j][row];
            transpose[j][row]= transpose[j][n-1];
            transpose[j][n-1]= temp;
        }

        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                System.out.print(transpose[i][j]+" ");
            }
            System.out.println();
        }
    }
}
// int temp1 = 0;
//         for(int i = n-1;i>=0;i--){
//              for(int j=m-1;j>=0;j--){
//                 temp1= arr[j][i];
//                 arr[j][i] = arr[i][j];
//                 arr[i][j]=temp1;
//                 System.out.print(arr[j][i]);
//              }
//             System.out.println();
//         }
//         int temp[][] = new int[1][1];
//         for(int i =0;i<n/2;i++){
//             temp[0] = arr[(n-i)-1];
//             arr[(n-i)-1]= arr[i];
//             arr[i]=temp[0];
//         }
//         for(int i=0;i<n;i++){
//             for(int j=0;j<m;j++){
//                 System.out.print(arr[i][j]+" ");
//             }
//             System.out.println();
//         }