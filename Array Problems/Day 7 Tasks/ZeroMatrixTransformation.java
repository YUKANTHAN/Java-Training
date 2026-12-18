import java.util.*;
public class ZeroMatrixTransformation{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n= sc.nextInt();
        int m = sc.nextInt();
        int arr[][]=new int[n][m];
        for(int i=0;i<n;i++)
            for(int j=0;j<m;j++)
                arr[i][j]= sc.nextInt();
        int a = 0;
        int b=0;
        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                if(arr[i][j]==0){
                       a=i;
                       b=j;
                }
            }
        }
        for(int i=0;i<n;i++)
            arr[i][b]=0;
        for(int j=0;j<m;j++)
            arr[a][j]=0;
        
        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                System.out.print(arr[i][j]+" ");
            }
            System.out.println();
        }
    }
}