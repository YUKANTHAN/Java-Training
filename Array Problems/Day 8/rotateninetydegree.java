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
        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                System.out.print(transpose[i][j]+" ");
            }
            System.out.println();
        }
        int start =0;
        int end = 0;
        int temp = 0;
        for(int i = 0;i<n;i++){
        while(start<end){
            temp = arr[i][start];
            arr[i][start] = arr[i][end];
            arr[i][end] = temp;
            start++;
            end--;
        }
    }
    for(int  i =n-1;i>=0;i--){
        for(int j=0;j<m;j--){
            System.out.print(arr[i][j]);
        }
        System.out.println();
    }
    }
}
