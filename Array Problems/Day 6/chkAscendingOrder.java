import java.util.Scanner;

public class chkAscendingOrder {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n= sc.nextInt();
        int arr[]= new int[n];
        String res = "Ascending Order ";
        for(int i=0 ; i<n;i++){
            arr[i]= sc.nextInt();
        }
        for(int i =0;i<n-1;i++){
            if(arr[i]<arr[i+1]){
                continue;
            }
            else
                res ="Not Ascending Order";
                break;
        }
        System.out.println(res);
    }
}
