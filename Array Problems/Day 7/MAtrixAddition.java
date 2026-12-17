import java.util.*;
public class MAtrixAddition {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int arr[][]=new int[n][n];
        for(int i =0;i<n;i++)
            for(int j=0;j<n;j++)
                arr[i][j]=sc.nextInt();
        int arr2[][]=new int[n][n];
        for(int i =0;i<n;i++)
            for(int j=0;j<n;j++)
                arr2[i][j]=sc.nextInt();
        
        
        
        int sum[][]=new int[n][n];
        for(int i =0;i<n;i++)
            for(int j=0;j<n;j++)
                sum[i][j]=arr[i][j]+arr2[i][j];
        
        
        
        
        
        for(int i =0;i<n;i++){
            for(int j=0;j<n;j++)
                System.out.print(sum[i][j]+" ");
            System.out.println();
        }

        }
    }

