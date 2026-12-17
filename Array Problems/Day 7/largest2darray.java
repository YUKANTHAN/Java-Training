import java.util.Scanner;

public class largest2darray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n= sc.nextInt();
        int arr[][] = new int[n][n];
        int max = Integer.MIN_VALUE;
        for(int i =0;i<n;i++)
            for(int j=0;j<n;j++)
                arr[i][j]= sc.nextInt();
        for(int i =0;i<n;i++)
            for(int j=0;j<n;j++)
                if(arr[i][j]>max)
                    max = arr[i][j];
        System.out.print("Max: "+max);
    }
}
