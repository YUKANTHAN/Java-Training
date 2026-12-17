import java.util.*;
public class MaxProd{

    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n=sc.nextInt();
        int arr[] = new int[n];
        for(int i=0;i<n;i++)
            arr[i]=sc.nextInt();
        int max=1;
        for(int i=0;i<n;i++){
            for(int j=i+1;j<n;j++){
                if(max<arr[i]*arr[j])
                    max=arr[i]*arr[j];
            }
    }
    System.out.println(max);
}}