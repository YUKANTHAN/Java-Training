import java.util.Scanner;

public class interFirstAndLastRows {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n=sc .nextInt();
        int m =sc.nextInt();
        int arr[][] = new int[n][m];
        for(int i=0;i<n;i++)
            for(int j=0;j<m;j++)
                arr[i][j]= sc.nextInt();
        int temp[][] = new int[1][1];
        temp[0]=arr[0];
        arr[0]= arr[n-1];
        arr[n-1]= temp[0];

        // int row=0;
        // int temp=0;
        // for(int j=0;j<m;j++){
        //     temp=arr[row][j];
        //     arr[row][j]= arr[n-1][j];
        //     arr[n-1][j]= temp;
        // }
        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                System.out.print(arr[i][j]+" ");
            }
            System.out.println();
        }
    }
}
