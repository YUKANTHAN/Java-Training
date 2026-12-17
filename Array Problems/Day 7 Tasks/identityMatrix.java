import java.util.*;
public class IdentityMatrix{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n=sc.nextInt();
        int m = sc.nextInt();
        int arr[][] = new int[n][m];
        for(int i=0;i<n;i++)
            for(int j=0;j<m;j++)
                arr[i][j]= sc.nextInt();
        boolean flag = false;
        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                if(i == j ){
                if( arr[i][j]==1)
                    flag = true;
                else 
                    flag = false;
                }
            }
        }
        if(flag == true)
            System.out.println("Identity Matrix");
        else
            System.out.println("Not an Identity Matrix");     
    }
}