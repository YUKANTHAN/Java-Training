import java.util.Scanner;

public class prefixSum {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n= sc.nextInt();
        int arr[] = new int[n];
        for(int i=0;i<n;i++){
            arr[i] = sc.nextInt();
        }
        int res[] = new int[n];
        System.out.print("Start: ");
        int st = sc.nextInt();
        System.out.print("End: ");
        int end = sc.nextInt();
        int sum=0;
        for(int i=0;i<n;i++){
            System.out.print(arr[i]+" ");
        }
        for(int i=st;i<=end;i++){
            sum +=arr[i];
        }
        System.out.println();
        System.out.println(sum);
    }
}
