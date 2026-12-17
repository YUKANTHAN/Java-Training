import java.util.*;
public class searchTwoD{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int m= sc.nextInt();
        int arr[][] = new int[n][m];
        for(int i=0;i<n;i++)
            for(int j=0;j<m;j++)
                arr[i][j]= sc.nextInt();
        int k =sc.nextInt();
        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                if(arr[i][j]==k){
                    System.out.println("Row: "+(i+1));
                    System.out.println("Column: "+(j+1));
                }
            }
        }
    }
}