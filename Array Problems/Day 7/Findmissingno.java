import java.util.Scanner;

public class Findmissingno {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n=sc.nextInt();
        int arr[] = new int[n];
        int sumOfN=(n*(n+1))/2;
        n-=1;
        int sumofArray=0;
        
        for(int i =0;i<n;i++)
            arr[i]=sc.nextInt();
        for(int i =0;i<n;i++){
            sumofArray+=arr[i];
        }
        System.out.println("Missing Number: "+(sumOfN-sumofArray));
    }
}
