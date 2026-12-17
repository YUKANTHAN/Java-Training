import java.util.Scanner;

public class circularDifferenceMyApproach2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int arr[] = new int[n+1];
        
        for(int i =0;i<n;i++)
            arr[i]= sc.nextInt();
        arr[n]=arr[0];
        for(int i=0;i<n;i++){
            System.out.print(arr[i+1]-arr[i]+" ");
        }
        // System.out.print(arr[0]-arr[n-1]);
    }
}
