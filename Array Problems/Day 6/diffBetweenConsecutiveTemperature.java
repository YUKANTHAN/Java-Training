import java.util.Scanner;

public class diffBetweenConsecutiveTemperature {
    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);
        System.out.print("Enter Array Size: ");
        int n = sc.nextInt();
        int arr[] = new int[n];
        int arr2[]=new int[n-1];
        for(int i =0;i<n;i++){
            System.out.print("Enter element "+(i+1)+": ");
            arr[i]=sc.nextInt();
        }
        for(int i=0;i<n-1;i++){
            arr2[i]=arr[i+1]-arr[i];
        }
        System.out.print("{ ");
        for(int i=0;i<arr2.length;i++)
            System.out.print(arr2[i]+" ");
        System.out.print("}");
    }
}
