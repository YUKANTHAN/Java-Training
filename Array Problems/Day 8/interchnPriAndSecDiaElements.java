import java.util.Scanner;

public class  interchnPriAndSecDiaElements{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int m= sc.nextInt();
        int arr[][]= new int[n][m];
        for(int i = 0;i<n;i++)
            for(int j=0;j<n;j++)
                arr[i][j] = sc.nextInt();
            int temp = 0;
        for(int i = 0;i<n;i++){
            for(int j=0;j<m;j++){
                System.out.print(arr[i][j]+" ");
            }
            System.out.println();
        }
        for (int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                if((i+j) == n-1){
                    temp = arr[i][i];
                    arr[i][i]=arr[i][j];
                    arr[i][j]=temp;
                }
            }
        }   
        for(int i = 0;i<n;i++){
            for(int j=0;j<m;j++){
                System.out.print(arr[i][j]+" ");
            }
            System.out.println();
        }
    }
}