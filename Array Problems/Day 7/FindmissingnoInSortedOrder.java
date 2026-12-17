import java.util.Scanner;

public class FindmissingnoInSortedOrder {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n =sc.nextInt();
        n-=1;
        int arr[] = new int[n];
        int diff =0;
        for(int i = 0 ;i<n;i++)
            arr[i] = sc.nextInt();
        for(int i=0 ; i<n-3;i++){
            if(arr[i+1]-arr[i]==arr[i+2]-arr[i+1]){
                diff=arr[i+1]-arr[i];
            }
            else
                diff=arr[i+2]-arr[i+1];
        }
        for(int i=0;i<n-3;i++){
            if(arr[i+1]-arr[i]==diff){
                continue;
            }
            else
                System.out.println(arr[i]+diff);
        }
    }
}


//0 1   2   3   4       5   
//i i+1 i+2 i+3   