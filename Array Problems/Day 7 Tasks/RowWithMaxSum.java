import java.util.*;
public class RowWithMaxSum{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n=sc.nextInt();
        int m=sc.nextInt();
        int arr[][]= new int[n][m];
        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                arr[i][j]= sc.nextInt();
            }
        }
        int max=Integer.MIN_VALUE;
        int sum=0;
        int row=0;
        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
             System.out.println(arr[i][j]+" ");
            }
            System.out.println();
        }
        for(int i = 0;i<n;i++){
            sum = 0;
            for(int j=0;j<n;j++){
                sum+=arr[i][j];
            }
            //System.out.println(sum);
            if(sum>max){
                max=sum;
                row=i+1;
            }
        }
        System.out.println(row);
        System.out.println(max);
    }
}